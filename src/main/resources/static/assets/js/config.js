window.APP_CONFIG = {
  apiBaseUrl: "http://localhost:8080", // Spring Boot backend
  endpoints: {
    patients: {
      list: "/api/patients",
      create: "/api/patients",
      show: (id) => `/api/patients/${id}`,
      orders: (id) => `/api/patients/${id}/orders`
    },
    tests: {
      list: "/api/tests",
      create: "/api/tests"
    },
    orders: {
      list: "/api/orders",
      create: "/api/orders"
    },
    reports: {
      show: (id) => `/api/reports/${id}`,
      whatsapp: (id) => `/api/integrations/whatsapp/reports/${id}` // change if you prefer /api/whatsapp/reports/{id}
    }
  },
  i18nDefault: "en",
  mock: false // set false for real backend
};
