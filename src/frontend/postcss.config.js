/** @type {import('postcss').ProcessOptions} */
module.exports = {
  plugins: {
    // En V4 ya no se usa `tailwindcss` aquí, sino el paquete separado:
    '@tailwindcss/postcss': {},
    autoprefixer: {}
  }
};
