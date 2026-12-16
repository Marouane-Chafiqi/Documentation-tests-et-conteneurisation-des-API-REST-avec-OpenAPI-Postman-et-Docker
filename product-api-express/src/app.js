const express = require('express'), fs = require('fs'), path = require('path');
const swaggerUi = require('swagger-ui-express'), yaml = require('js-yaml');
const db = require('./db');
const app = express();
app.use(express.json());
const spec = yaml.load(fs.readFileSync(path.join(__dirname, '../docs/express-openapi.yaml'), 'utf8'));
app.use('/api-docs', swaggerUi.serve, swaggerUi.setup(spec));
app.get('/health', (q, r) => r.send('ok'));
app.use('/api', (q, r, next) =>
  q.get('Authorization') === `Bearer ${process.env.API_KEY || 'secret123'}` ? next() : r.sendStatus(401));
const wrap = f => (q, r, next) => f(q, r).catch(next);
const okPrice = p => typeof p === 'number' && p >= 0;

app.get('/api/products', wrap(async (q, r) => r.json((await db.query('SELECT * FROM products'))[0])));
app.post('/api/products', wrap(async (q, r) => {
  const { name, price } = q.body || {};
  if (!name || !okPrice(price)) return r.sendStatus(400);
  const [x] = await db.query('INSERT INTO products(name,price) VALUES(?,?)', [name, price]);
  r.status(201).json({ id: x.insertId, name, price });
}));
app.patch('/api/products/:id/price', wrap(async (q, r) => {
  const { price } = q.body || {};
  if (!okPrice(price)) return r.sendStatus(400);
  await db.query('UPDATE products SET price=? WHERE id=?', [price, q.params.id]);
  const [rows] = await db.query('SELECT * FROM products WHERE id=?', [q.params.id]);
  rows.length ? r.json(rows[0]) : r.sendStatus(404);
}));
module.exports = app;
