import { useEffect, useMemo, useState } from "react";
import { fetchAllReports } from "./api";

const EXCHANGE_ORDER = ["IN", "US", "DE", "CN", "UK"];

function formatPercent(value) {
  const sign = value > 0 ? "+" : "";
  return `${sign}${Number(value).toFixed(2)}%`;
}

function App() {
  const [reportMap, setReportMap] = useState({});
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");
  const [selectedExchange, setSelectedExchange] = useState("ALL");

  useEffect(() => {
    async function loadData() {
      try {
        setLoading(true);
        const data = await fetchAllReports();
        setReportMap(data);
        setError("");
      } catch (err) {
        setError(err instanceof Error ? err.message : "Unknown error");
      } finally {
        setLoading(false);
      }
    }

    loadData();
  }, []);

  const visibleExchanges = useMemo(() => {
    const exchanges = EXCHANGE_ORDER.filter((code) => reportMap[code]);
    if (selectedExchange === "ALL") {
      return exchanges;
    }
    return exchanges.filter((code) => code === selectedExchange);
  }, [reportMap, selectedExchange]);

  return (
    <main className="app-shell">
      <header className="hero">
        <p className="eyebrow">Java 25 + Spring Boot 3.5 + React</p>
        <h1>Global Stock Exchange Top 5 Reports</h1>
        <p>
          Curated reports for India, United States, Germany, China, and the
          United Kingdom.
        </p>
      </header>

      <section className="controls">
        <label htmlFor="exchange-select">Exchange</label>
        <select
          id="exchange-select"
          value={selectedExchange}
          onChange={(event) => setSelectedExchange(event.target.value)}
        >
          <option value="ALL">All Exchanges</option>
          {EXCHANGE_ORDER.map((code) => (
            <option key={code} value={code}>
              {code}
            </option>
          ))}
        </select>
      </section>

      {loading && <p className="status">Loading latest reports...</p>}
      {error && <p className="status error">{error}</p>}

      <section className="exchange-grid">
        {!loading &&
          !error &&
          visibleExchanges.map((exchangeCode) => {
            const exchangeData = reportMap[exchangeCode];
            return (
              <article className="card" key={exchangeCode}>
                <div className="card-header">
                  <h2>{exchangeData.exchangeName}</h2>
                  <span>{exchangeData.exchangeCode}</span>
                </div>

                <table>
                  <thead>
                    <tr>
                      <th>Symbol</th>
                      <th>Company</th>
                      <th>Price</th>
                      <th>Change</th>
                      <th>Type</th>
                    </tr>
                  </thead>
                  <tbody>
                    {exchangeData.topReports.map((row) => (
                      <tr key={row.symbol}>
                        <td>{row.symbol}</td>
                        <td>{row.companyName}</td>
                        <td>{Number(row.price).toLocaleString()}</td>
                        <td
                          className={
                            Number(row.changePercent) >= 0 ? "up" : "down"
                          }
                        >
                          {formatPercent(row.changePercent)}
                        </td>
                        <td>{row.reportType}</td>
                      </tr>
                    ))}
                  </tbody>
                </table>
              </article>
            );
          })}
      </section>
    </main>
  );
}

export default App;
