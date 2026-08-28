# Satinova Glow Cart

This project was generated from a donor template (`/home/dup-ctor/templ-constr-assets/MarketAppDonor`) by
TemplateForge. Application type: **Market**.

- Package: `satinova.cosmetics.satinovaglowcart`
- Project name: `Satinova Glow Cart`

## Generated content structure

- `../data/model/ProductCategory` — category definitions; values must
  reuse the string resources created for categories, not new literals.
- `../data/repository/ProductRepository.kt` — catalog of product/service
  objects (8-15 total), evenly distributed across categories, each with
  a 3-5 sentence description and a realistic price.
- `../data/model/Benefit.kt` (`productBenefits`) — 3 short benefit
  statements (quality, warranty, necessity) with icons matching the text.
- Category string resources follow the naming convention
  `product_category_<category_name>_title`.

## Working in this repo

- Keep changes scoped to what the current task asks for — this is a
  freshly generated project, not a hand-maintained one, so don't
  "clean up" unrelated files.
- Preserve the existing package structure and naming conventions found
  in the generated code instead of introducing new patterns.
- Do not modify build/gradle configuration, project name, package name,
  or app id — those were set intentionally during generation.
- Do not change business logic or UI code — limit changes strictly to
  the placeholder data described above (categories, resources,
  repository objects, benefits).
- When filling in placeholder data (strings, repository objects, etc.),
  match the style and format already used elsewhere in the file.
- All generated text (category names, string resources, descriptions,
  benefit text) must be written in English, even if the task's input
  (e.g. the topic) is given in another language.
