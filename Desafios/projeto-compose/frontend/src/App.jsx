import { useCallback, useEffect, useMemo, useState } from "react";

const API_URL = "/api/v1/cars";

const colorSwatches = {
  branco: "#e9e9df",
  branca: "#e9e9df",
  preto: "#393a39",
  preta: "#393a39",
  prata: "#aeb7bd",
  cinza: "#858c91",
  vermelho: "#d76c59",
  vermelha: "#d76c59",
  azul: "#6689a2",
  verde: "#7d9273",
  amarelo: "#d7b45a",
};

function CarIcon({ className = "" }) {
  return (
    <svg
      aria-hidden="true"
      className={className}
      fill="none"
      viewBox="0 0 64 40"
    >
      <path
        d="m11 25 4-11c.8-2.2 2.7-3.6 5-3.6h23c2.4 0 4.5 1.4 5.3 3.7L52 25l4 2.3a3 3 0 0 1 1.5 2.6v3.4a2 2 0 0 1-2 2H8a2 2 0 0 1-2-2v-3.4a3 3 0 0 1 1.5-2.6L11 25Z"
        stroke="currentColor"
        strokeLinecap="round"
        strokeLinejoin="round"
        strokeWidth="2"
      />
      <path
        d="m16 24 3-8.3c.2-.8.9-1.3 1.7-1.3h21c.8 0 1.5.5 1.8 1.3l3 8.3H16Z"
        stroke="currentColor"
        strokeLinejoin="round"
        strokeWidth="2"
      />
      <path
        d="M14 30h.1M50 30h.1"
        stroke="currentColor"
        strokeLinecap="round"
        strokeWidth="5"
      />
    </svg>
  );
}

function formatDate(value) {
  if (!value) return null;
  const date = new Date(value);
  if (Number.isNaN(date.getTime())) return null;
  return new Intl.DateTimeFormat("pt-BR", {
    day: "2-digit",
    month: "short",
    year: "numeric",
  }).format(date);
}

async function getErrorMessage(response) {
  try {
    const body = await response.json();
    return body.message || body.error || "Não foi possível concluir a solicitação.";
  } catch {
    return "Não foi possível concluir a solicitação.";
  }
}

function App() {
  const [cars, setCars] = useState([]);
  const [loading, setLoading] = useState(true);
  const [loadError, setLoadError] = useState("");
  const [search, setSearch] = useState("");
  const [formOpen, setFormOpen] = useState(false);
  const [name, setName] = useState("");
  const [color, setColor] = useState("");
  const [saving, setSaving] = useState(false);
  const [formError, setFormError] = useState("");
  const [notice, setNotice] = useState("");

  const loadCars = useCallback(async () => {
    setLoading(true);
    setLoadError("");
    try {
      const response = await fetch(`${API_URL}/`, {
        headers: { Accept: "application/json" },
      });
      if (!response.ok) {
        throw new Error(await getErrorMessage(response));
      }
      const data = await response.json();
      if (!Array.isArray(data)) {
        throw new Error("A resposta do servidor está em um formato inesperado.");
      }
      setCars(data);
    } catch (error) {
      setLoadError(error.message || "Não foi possível carregar os carros.");
    } finally {
      setLoading(false);
    }
  }, []);

  useEffect(() => {
    loadCars();
  }, [loadCars]);

  const visibleCars = useMemo(() => {
    const query = search.trim().toLocaleLowerCase("pt-BR");
    if (!query) return cars;
    return cars.filter((car) =>
      `${car.name} ${car.color}`.toLocaleLowerCase("pt-BR").includes(query),
    );
  }, [cars, search]);

  async function handleSubmit(event) {
    event.preventDefault();
    setFormError("");
    setNotice("");
    setSaving(true);
    try {
      const response = await fetch(`${API_URL}/new_car`, {
        method: "POST",
        headers: {
          Accept: "application/json",
          "Content-Type": "application/json",
        },
        body: JSON.stringify({ name: name.trim(), color: color.trim() }),
      });
      if (!response.ok) {
        throw new Error(await getErrorMessage(response));
      }
      const createdCar = await response.json();
      setCars((currentCars) => [createdCar, ...currentCars]);
      setName("");
      setColor("");
      setFormOpen(false);
      setNotice(`${createdCar.name} foi adicionado à sua garagem.`);
    } catch (error) {
      setFormError(error.message || "Não foi possível cadastrar o carro.");
    } finally {
      setSaving(false);
    }
  }

  function toggleForm() {
    setFormError("");
    setNotice("");
    setFormOpen((isOpen) => !isOpen);
  }

  return (
    <main className="app-shell">
      <header className="topbar">
        <a aria-label="Garagem, início" className="brand" href="/">
          <span className="brand-mark">
            <CarIcon />
          </span>
          <span>garagem<span className="brand-period">.</span></span>
        </a>
        <span className="topbar-caption">SUA COLEÇÃO, EM UM SÓ LUGAR</span>
      </header>

      <section className="hero">
        <div className="hero-copy">
          <div className="eyebrow"><span /> SUA GARAGEM DIGITAL</div>
          <h1>Todo carro tem<br />uma <span>história.</span></h1>
          <p>Guarde os detalhes dos seus carros favoritos e deixe sua coleção ganhar vida.</p>
        </div>
        <div aria-hidden="true" className="hero-art">
          <div className="hero-orbit orbit-one" />
          <div className="hero-orbit orbit-two" />
          <CarIcon className="hero-car" />
          <span className="hero-star star-one">✳</span>
          <span className="hero-star star-two">✳</span>
          <span className="hero-art-label">COLECIONE O QUE TE MOVE</span>
        </div>
      </section>

      <section aria-label="Sua coleção" className="collection">
        <div className="section-heading">
          <div>
            <p className="eyebrow section-eyebrow">A COLEÇÃO</p>
            <h2>Seus carros<span className="heading-period">.</span></h2>
          </div>
          <button
            aria-expanded={formOpen}
            className="add-button"
            onClick={toggleForm}
            type="button"
          >
            <span aria-hidden="true">{formOpen ? "−" : "+"}</span>
            {formOpen ? "Fechar formulário" : "Adicionar carro"}
          </button>
        </div>

        {notice && (
          <div className="notice" role="status">
            <span aria-hidden="true">✓</span> {notice}
            <button aria-label="Dispensar aviso" onClick={() => setNotice("")} type="button">×</button>
          </div>
        )}

        {formOpen && (
          <form className="car-form" onSubmit={handleSubmit}>
            <div className="form-heading">
              <div>
                <p className="eyebrow section-eyebrow">NOVO INTEGRANTE</p>
                <h3>Qual é o próximo?</h3>
              </div>
              <CarIcon className="form-car-icon" />
            </div>
            <div className="form-fields">
              <label>
                Nome do carro
                <input
                  autoComplete="off"
                  maxLength={150}
                  onChange={(event) => setName(event.target.value)}
                  placeholder="Ex.: Porsche 911"
                  required
                  value={name}
                />
              </label>
              <label>
                Cor
                <input
                  autoComplete="off"
                  maxLength={100}
                  onChange={(event) => setColor(event.target.value)}
                  placeholder="Ex.: Verde"
                  required
                  value={color}
                />
              </label>
              <button className="submit-button" disabled={saving} type="submit">
                {saving ? "Salvando..." : "Salvar carro"}
                {!saving && <span aria-hidden="true">↗</span>}
              </button>
            </div>
            {formError && <p className="error-message" role="alert">{formError}</p>}
          </form>
        )}

        <div className="collection-toolbar">
          <p>
            {loading ? "Carregando coleção..." : `${cars.length} ${cars.length === 1 ? "carro cadastrado" : "carros cadastrados"}`}
          </p>
          <label className="search-box">
            <svg aria-hidden="true" fill="none" viewBox="0 0 20 20">
              <circle cx="8.8" cy="8.8" r="5.8" stroke="currentColor" strokeWidth="1.6" />
              <path d="m13.2 13.2 4 4" stroke="currentColor" strokeLinecap="round" strokeWidth="1.6" />
            </svg>
            <input
              aria-label="Buscar por nome ou cor"
              onChange={(event) => setSearch(event.target.value)}
              placeholder="Buscar carro..."
              value={search}
            />
          </label>
        </div>

        {loadError ? (
          <div className="empty-state error-state">
            <span className="empty-icon">!</span>
            <h3>Não conseguimos carregar sua coleção.</h3>
            <p>{loadError}</p>
            <button className="retry-button" onClick={loadCars} type="button">Tentar novamente</button>
          </div>
        ) : loading ? (
          <div aria-label="Carregando carros" className="car-grid" aria-busy="true">
            {[1, 2, 3].map((item) => <div className="car-skeleton" key={item} />)}
          </div>
        ) : visibleCars.length ? (
          <div className="car-grid">
            {visibleCars.map((car, index) => {
              const swatch = colorSwatches[car.color?.toLocaleLowerCase("pt-BR")] || "#a2a78d";
              return (
                <article className="car-card" key={car.id || `${car.name}-${index}`}>
                  <div className="car-card-visual">
                    <span className="car-number">{String(index + 1).padStart(2, "0")}</span>
                    <div className="car-art-circle" style={{ "--car-swatch": swatch }}>
                      <CarIcon className="card-car-icon" />
                    </div>
                    <span className="car-card-sparkle">✳</span>
                  </div>
                  <div className="car-card-info">
                    <div>
                      <h3>{car.name}</h3>
                      <p><span className="color-dot" style={{ backgroundColor: swatch }} />{car.color}</p>
                    </div>
                    {formatDate(car.createdAt) && <time>{formatDate(car.createdAt)}</time>}
                  </div>
                </article>
              );
            })}
          </div>
        ) : (
          <div className="empty-state">
            <span className="empty-icon"><CarIcon /></span>
            <h3>{search ? "Nenhum carro encontrado." : "Sua garagem está esperando."}</h3>
            <p>{search ? "Tente buscar por outro nome ou cor." : "Adicione seu primeiro carro e comece a montar sua coleção."}</p>
            {!search && (
              <button className="retry-button" onClick={() => setFormOpen(true)} type="button">
                Adicionar primeiro carro <span aria-hidden="true">↗</span>
              </button>
            )}
          </div>
        )}
      </section>

      <footer className="footer">
        <span>FEITO PARA QUEM AMA O CAMINHO.</span>
        <CarIcon />
        <span>GARAGEM DIGITAL · 2026</span>
      </footer>
    </main>
  );
}

export default App;
