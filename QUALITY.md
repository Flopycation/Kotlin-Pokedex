# Estándar de calidad y mantenimiento

**Repositorio:** Kotlin-Pokedex · **Ámbito:** Aplicación Kotlin Android importada · **Fecha:** 2026-12-10.

Este documento complementa el README y, si existe, la guía original de contribución. No sustituye licencias, autoría, instrucciones docentes ni versiones ya fijadas. Los cambios funcionales se revisan de forma independiente.

## Código limpio

- Nombres descriptivos y coherentes con el lenguaje y el código existente; evitar abreviaturas oscuras y variables sin significado. Funciones pequeñas y con una responsabilidad clara.
- Comentarios que expliquen el motivo de una decisión, restricciones o casos no evidentes. Documentar interfaces públicas, entradas, salidas, errores y efectos secundarios. No repetir literalmente el código ni comentar cada línea.
- Eliminar duplicación únicamente cuando preserve el comportamiento; evitar complejidad prematura. Validar entradas en sus fronteras y tratar errores explícitamente.
- Mantener formato consistente, dependencias justificadas y configuración separada. No registrar ni versionar secretos, datos personales ni archivos generados innecesarios.

## Criterios específicos

Conservar licencia MIT, autoría, avisos y contributing.md existente. Mantener convenciones Kotlin y no introducir cambios incompatibles con el proyecto original.

## Verificación antes de integrar

Validar el wrapper y SDK, pruebas unitarias y compilación local; revisar el workflow reviewdog antes de habilitar o modificar automatizaciones.

Cada cambio debe incluir una descripción del problema, una prueba reproducible (normal, frontera y error cuando aplique), resultado observado y limitaciones. Revisar diff y autoría; evitar cambios masivos sin pruebas. Mantener cambios de comportamiento separados de formato/documentación. No activar facturación, publicar información ni modificar visibilidad por esta guía.

## Estado de esta revisión

Se ha comprobado el árbol y la presencia del README de la rama principal. Este documento fija criterios para futuros cambios; no certifica que todos los archivos los cumplan ni que hayan compilado o superado pruebas. La revisión línea por línea, las pruebas funcionales y las correcciones de cada programa deben acreditarse en sus propios cambios.

## Ingeniería avanzada y criterios de aceptación — 2026-12-10

- Diseñar con separación de responsabilidades, contratos explícitos, composición y funciones comprobables. Introducir abstracciones solo ante necesidades reales. Usar recursión cuando modele naturalmente árboles o estructuras anidadas; caso base, progreso, profundidad acotada, pruebas de ciclos y alternativa iterativa cuando proceda.
- Medir complejidad, latencia, memoria y límites antes de optimizar. Acotar colas, tareas concurrentes, tiempo de ejecución y reintentos; evitar trabajo y dependencias innecesarios. No prometer escalabilidad sin mediciones.
- Documentar API, supuestos, errores, invariantes, ejemplos de uso y decisiones de arquitectura; nombres descriptivos según el lenguaje; comentarios útiles, no redundantes. No cambiar interfaces públicas sin pruebas de regresión.
- Seguridad por diseño: mínimo privilegio, configuración segura, validación de entradas, codificación contextual de salida, gestión de errores, datos mínimos, secretos fuera de Git y revisión de dependencias. No ejecutar código de vigilancia o extracción de datos personales; revisar defensivamente su alcance. Conservar licencias y autoría.
- UX/UI cuando aplique: navegación clara, etiquetas de formularios, teclado y foco visible, contraste, estados de carga/vacío/error, diseño adaptable y pruebas con usuarios o dispositivos. Objetivo WCAG 2.2 AA, no certificación automática.
- Puerta de integración: revisar cambios, pruebas unitarias/de integración/regresión, análisis estático, compilación y prueba de uso según el proyecto. No ejecutar código histórico, instalar dependencias, activar servicios facturables o CI sin verificar previamente su necesidad y coste. Mantener ramas principales intactas hasta superar los controles.

### Fuentes oficiales consultadas

- OWASP ASVS 5.0.0: https://asvs.owasp.org/downloads/; Top 10:2025: https://top10.owasp.org/2025/.
- NIST SSDF 1.1 final: https://csrc.nist.gov/pubs/sp/800/218/final; 1.2 consultada como borrador: https://csrc.nist.gov/pubs/sp/800/218/r1/ipd.
- WCAG 2.2: https://www.w3.org/TR/WCAG22/.
- Python PEP 8/257: https://peps.python.org/pep-0008/ y https://peps.python.org/pep-0257/; Kotlin: https://kotlinlang.org/docs/coding-conventions.html.

### Inventario de revisión por archivo

Instantánea del árbol de la rama de revisión antes de esta actualización: `a25449af3e9d9ac602df998c86d04748f80f11e5`. 160 entradas versionadas (OTRO: 6; TEXTO_TECNICO: 92; RECURSO_O_GENERADO: 57; DOCUMENTO: 5). Inventario completo de rutas, no auditoría de contenido. Las categorías son heurísticas por ruta/extensión; no acreditan el tipo real. Todo archivo queda **pendiente de comprobación individual** salvo evidencia específica documentada en otro cambio. Los recursos binarios, generados y de terceros se revisan por procedencia, integridad, licencia y necesidad, no se reescriben para añadir comentarios. El fichero QUALITY.md se modifica después de esta instantánea.

<details><summary>Inventario completo de rutas</summary>

```text
OTRO	73034ae167f62cd3719a6603fad36e930f0e3c74	".github/CODEOWNERS"
TEXTO_TECNICO	922327034bfaecb24d35081287e5a0037bbb33c3	".github/dependabot.yml"
TEXTO_TECNICO	1c50b72e89e55007c4d502115ad74c28e8045dcd	".github/workflows/reviewdog.yml"
OTRO	e52694bf756dda699c1abac5b0655f8c5775af3d	".gitignore"
RECURSO_O_GENERADO	96ee827cd9476b74f4574abd496d43913fa46f2e	".idea/.name"
RECURSO_O_GENERADO	23f109501fcc807c9f281c6a6e7735e17471cfc8	".idea/codeStyles/Project.xml"
RECURSO_O_GENERADO	79ee123c2b23e069e35ed634d687e17f731cc702	".idea/codeStyles/codeStyleConfig.xml"
RECURSO_O_GENERADO	fb7f4a8a465d42b4a0390d464b83b99e8465bba7	".idea/compiler.xml"
RECURSO_O_GENERADO	2aa056da349dddd834c2c648fc49c936f390dbfc	".idea/google-java-format.xml"
RECURSO_O_GENERADO	e34606ccde7a9d4b04ae93b6d8a8a158820381de	".idea/jarRepositories.xml"
RECURSO_O_GENERADO	90709f060dd0a404dae4d2bfc39464badb7ce7c2	".idea/misc.xml"
DOCUMENTO	b9abf881ff4e742dff44bbe027769e216571a35a	"LICENSE"
DOCUMENTO	1890676a1f33b36f3c80c55e9abcd8e2315092cf	"QUALITY.md"
DOCUMENTO	85007caeead76508908119480a6c3b28409f9184	"README.es.md"
DOCUMENTO	fb3e8adc8e586f8a3594abb12bf9faaa72b23dfb	"README.md"
OTRO	796b96d1c402326528b4ba3c12ee9d92d0e212e9	"app/.gitignore"
TEXTO_TECNICO	f27484e3f346b70ba1f22b09b409f7ebd2e018f7	"app/build.gradle.kts"
OTRO	2f9dc5a47edc8241c18c1374b3f1fcf6396a829d	"app/proguard-rules.pro"
TEXTO_TECNICO	581834bd66f2988b76e396a354c9e9a42ab5f889	"app/src/androidTest/java/dev/marcosfarias/pokedex/DashboardTests.kt"
TEXTO_TECNICO	ac7d6f7e927951c790895910207aad396c52fbb8	"app/src/androidTest/java/dev/marcosfarias/pokedex/ExampleInstrumentedTest.kt"
TEXTO_TECNICO	f79b23751bf6cc2a63351af7d684744eef311eeb	"app/src/androidTest/java/dev/marcosfarias/pokedex/FragmentNewsDetailsTest.kt"
TEXTO_TECNICO	fb84b868f8046bdbe3b4806dd8a0858dccda7bef	"app/src/androidTest/java/dev/marcosfarias/pokedex/HomeTest.kt"
TEXTO_TECNICO	cd3feab0054373eac31ea39c564ab59ec1fb87b0	"app/src/androidTest/java/dev/marcosfarias/pokedex/PokedexTest.kt"
TEXTO_TECNICO	d1b595fd6c959a8c49bcf5cc20a9e91279d8f73a	"app/src/androidTest/java/dev/marcosfarias/pokedex/robots/BaseRobot.kt"
TEXTO_TECNICO	71d33a5e2271e59cb8447d15b5ce5f1f03ede9f4	"app/src/main/AndroidManifest.xml"
RECURSO_O_GENERADO	b1bd4490a13dbdd3055c39bb2fd9374165398478	"app/src/main/ic_launcher-web.png"
TEXTO_TECNICO	ece10f5e921c915d5b270e851a360da96c113bdc	"app/src/main/java/dev/marcosfarias/pokedex/App.kt"
TEXTO_TECNICO	4ac0b8024c88fe66bba178a8969c497c8f7b73dd	"app/src/main/java/dev/marcosfarias/pokedex/MainActivity.kt"
TEXTO_TECNICO	c28c83a58ae6e3c4ccd5d252745d842462901717	"app/src/main/java/dev/marcosfarias/pokedex/PokedexGlideModule.kt"
TEXTO_TECNICO	52a48bfcd9cb89ee057b88c291fe382a6208e1fe	"app/src/main/java/dev/marcosfarias/pokedex/database/AppDatabase.kt"
TEXTO_TECNICO	b49a58f9fac9ac9728f890205911652e1958cf82	"app/src/main/java/dev/marcosfarias/pokedex/database/dao/PokemonDAO.kt"
TEXTO_TECNICO	1c2122ac93c524993aaa707550729f6e0c87be61	"app/src/main/java/dev/marcosfarias/pokedex/di/AppComponent.kt"
TEXTO_TECNICO	c48595bde9d36168cd0a234c5de5c7b843354e6f	"app/src/main/java/dev/marcosfarias/pokedex/di/DatabaseModule.kt"
TEXTO_TECNICO	d86e50077602bec11a9371e048a2fb89a11bd584	"app/src/main/java/dev/marcosfarias/pokedex/di/NetworkModule.kt"
TEXTO_TECNICO	9849180e840f46d9a2f060f8620d48eac73e3f3a	"app/src/main/java/dev/marcosfarias/pokedex/di/ViewModelsModule.kt"
TEXTO_TECNICO	106f1325c77d954637f4d4c915386b1baab7c111	"app/src/main/java/dev/marcosfarias/pokedex/model/Generation.kt"
TEXTO_TECNICO	2b05ce978040fd97c4e0028ef81f175d4e6b03cc	"app/src/main/java/dev/marcosfarias/pokedex/model/Menu.kt"
TEXTO_TECNICO	1148a32f868865683ec25e81ffb3b64fe8f1d6a4	"app/src/main/java/dev/marcosfarias/pokedex/model/News.kt"
TEXTO_TECNICO	e5092ba2440b10302bdc1805a115a8e0240fa7f4	"app/src/main/java/dev/marcosfarias/pokedex/model/Pokemon.kt"
TEXTO_TECNICO	9b2a87d5bf8cafbcb0da562cab39be258f5a8793	"app/src/main/java/dev/marcosfarias/pokedex/repository/PokemonService.kt"
TEXTO_TECNICO	bbd38e682c7d6f97dd21b144695e8c0a0c969bfc	"app/src/main/java/dev/marcosfarias/pokedex/ui/dashboard/DashboardFragment.kt"
TEXTO_TECNICO	56cf9377155c89488222f124e56bf0ee3d0e67e9	"app/src/main/java/dev/marcosfarias/pokedex/ui/dashboard/DashboardViewModel.kt"
TEXTO_TECNICO	bb3768714ee14f8df12c9807d4c182decb3c3684	"app/src/main/java/dev/marcosfarias/pokedex/ui/dashboard/ViewPagerAdapter.kt"
TEXTO_TECNICO	0398b5b9b32e20eb347a32d411f1095d109dcfc1	"app/src/main/java/dev/marcosfarias/pokedex/ui/dashboard/about/AboutFragment.kt"
TEXTO_TECNICO	160035a0b807d0191e1f0ae3a965000a00881fd2	"app/src/main/java/dev/marcosfarias/pokedex/ui/dashboard/evolution/EvolutionAdapter.kt"
TEXTO_TECNICO	a29bf8f163744c818530a4e2a879fe3fd29e5477	"app/src/main/java/dev/marcosfarias/pokedex/ui/dashboard/evolution/EvolutionFragment.kt"
TEXTO_TECNICO	5e322c55abc66fe8ad3301413a45a0676743e07a	"app/src/main/java/dev/marcosfarias/pokedex/ui/dashboard/moves/MovesFragment.kt"
TEXTO_TECNICO	d27388c4383f086225264971ee51b8126f6c4126	"app/src/main/java/dev/marcosfarias/pokedex/ui/dashboard/stats/StatsFragment.kt"
TEXTO_TECNICO	0ea8c092e90e9173c8d4bd3b96092dcbbce893ee	"app/src/main/java/dev/marcosfarias/pokedex/ui/generation/GenerationAdapter.kt"
TEXTO_TECNICO	8b61c9db062df28c2d93a35920be55c7058c2185	"app/src/main/java/dev/marcosfarias/pokedex/ui/generation/GenerationFragment.kt"
TEXTO_TECNICO	4903b9d0227489bef15aceee77205a9c6feb3cf2	"app/src/main/java/dev/marcosfarias/pokedex/ui/generation/GenerationViewModel.kt"
TEXTO_TECNICO	ec98cc63787435e84aa92cea3edc2608300a564f	"app/src/main/java/dev/marcosfarias/pokedex/ui/home/HomeFragment.kt"
TEXTO_TECNICO	37c245e96535da944fb372b39b25bccb76ecd886	"app/src/main/java/dev/marcosfarias/pokedex/ui/home/HomeViewModel.kt"
TEXTO_TECNICO	896fbe2f0752d86a16387e5a33701fd5c823045f	"app/src/main/java/dev/marcosfarias/pokedex/ui/home/MenuAdapter.kt"
TEXTO_TECNICO	e767924a31d48c72f558c930d7e25657cdbf820e	"app/src/main/java/dev/marcosfarias/pokedex/ui/home/NewsAdapter.kt"
TEXTO_TECNICO	2594c6d09277f5659c01be4aa160dccb10221574	"app/src/main/java/dev/marcosfarias/pokedex/ui/newsdetail/NewsDetailFragment.kt"
TEXTO_TECNICO	9a772894d7312aa0e5003396c4298eb43aea12fe	"app/src/main/java/dev/marcosfarias/pokedex/ui/pokedex/PokedexFragment.kt"
TEXTO_TECNICO	c2df4c38c0abb6d43f2d31b39239f59228f7bf66	"app/src/main/java/dev/marcosfarias/pokedex/ui/pokedex/PokedexViewModel.kt"
TEXTO_TECNICO	ad45e197d1b32750036efb935936558bc663d921	"app/src/main/java/dev/marcosfarias/pokedex/ui/pokedex/PokemonAdapter.kt"
TEXTO_TECNICO	4f1b6f3ab97f9456289ca6fd3e782950d72fc3cf	"app/src/main/java/dev/marcosfarias/pokedex/ui/search/SearchFragment.kt"
TEXTO_TECNICO	c8b5eb7e7d9d4b5a694c3f15d8b332caf30c3bea	"app/src/main/java/dev/marcosfarias/pokedex/utils/ImageLoadingListener.kt"
TEXTO_TECNICO	f2dcb7f09132df23027620416bac8fa06fb5338c	"app/src/main/java/dev/marcosfarias/pokedex/utils/ListStringConverter.kt"
TEXTO_TECNICO	ab4fdae9c283133e9168a0de8e02e275b7b2f32a	"app/src/main/java/dev/marcosfarias/pokedex/utils/PokemonColorUtil.kt"
TEXTO_TECNICO	c7bd21dbd86990cde81fea8abd3bf904b4546749	"app/src/main/res/drawable-v24/ic_launcher_foreground.xml"
TEXTO_TECNICO	3aa40528f89ec7a1f6f41c5bb11a03c39b613384	"app/src/main/res/drawable/background_item_pokemon.xml"
TEXTO_TECNICO	8791eceb0257da3801a8d350b0ab12b7b9723fc9	"app/src/main/res/drawable/background_item_pokemon_span.xml"
TEXTO_TECNICO	ceb441d192d7225abb94e408c4340128bed0666e	"app/src/main/res/drawable/background_search_bar.xml"
RECURSO_O_GENERADO	b2d2ca92ddf7269085b35cd3747e4a552269ab18	"app/src/main/res/drawable/close.png"
RECURSO_O_GENERADO	bfa9e46305e30832e9a7be17ff1f338344d6e247	"app/src/main/res/drawable/filter.png"
RECURSO_O_GENERADO	c4fbda089bb4d77536a2a0e6fd01a54ff7af910e	"app/src/main/res/drawable/gen1.png"
RECURSO_O_GENERADO	325530b1140b31259671412e1bb269e2a4d35bac	"app/src/main/res/drawable/gen2.png"
RECURSO_O_GENERADO	d023396985cb967e70950a0b5d5dcda160d3fcb3	"app/src/main/res/drawable/gen3.png"
RECURSO_O_GENERADO	dc7bf6e38fe4d36454e95475e0b0d50bebe5dfe3	"app/src/main/res/drawable/gen4.png"
RECURSO_O_GENERADO	0635835660e40bff0969c44782bb745148038e21	"app/src/main/res/drawable/gen5.png"
RECURSO_O_GENERADO	2638ef6b37b59a344f251b2fb4c3ca9a83458f5d	"app/src/main/res/drawable/gen6.png"
RECURSO_O_GENERADO	1573cb1970b7110d2e2fc0f5cb329390b3bb7eca	"app/src/main/res/drawable/gen7.png"
RECURSO_O_GENERADO	f9f484b873e0b7b922375fae2cdf2302ba4fd77e	"app/src/main/res/drawable/gen8.png"
TEXTO_TECNICO	2408e30d1751ecd910eace02fa947f67c0bbd1dd	"app/src/main/res/drawable/ic_launcher_background.xml"
RECURSO_O_GENERADO	091c4022276d58182ddc0647d0367ac5193a7c46	"app/src/main/res/drawable/map.png"
RECURSO_O_GENERADO	2853eb421460430078686361bc26806f0f53174a	"app/src/main/res/drawable/news1.png"
RECURSO_O_GENERADO	25bf25702821a8e2954f0fb58051e6f13c0586db	"app/src/main/res/drawable/news2.png"
RECURSO_O_GENERADO	b524adb3d1a3d4a685f2aa4b09798e56e8c5cbdc	"app/src/main/res/drawable/news3.png"
RECURSO_O_GENERADO	ab520fabbf5c6964f6660b597d021f3429615e3f	"app/src/main/res/drawable/news4.png"
RECURSO_O_GENERADO	ff6d4166fa19c07bf374ffbac90695528bf4444d	"app/src/main/res/drawable/poke001.png"
RECURSO_O_GENERADO	a243d4dbae8849918a04340822c35c7930c4e39f	"app/src/main/res/drawable/pokeball.png"
TEXTO_TECNICO	2f9f7ac869fc8c416e5b5296093e1055cfa4c0d7	"app/src/main/res/drawable/rounded_bottom_border.xml"
TEXTO_TECNICO	848882eb99ba0776fba8a6939caf203e95d78356	"app/src/main/res/drawable/rounded_bottom_border_red.xml"
TEXTO_TECNICO	ee7578535a545093c3f763d5f555300a159bf486	"app/src/main/res/drawable/rounded_top_border.xml"
RECURSO_O_GENERADO	adc6abc1cf8bc4bd4024c6d65d99d4d7d1b7fd69	"app/src/main/res/drawable/search.png"
TEXTO_TECNICO	92ffc8fd8301532f1c270f4bbe2d94febab03715	"app/src/main/res/font/circularstd.xml"
RECURSO_O_GENERADO	ba37192afb464c6afe6dbaf7c49c77ba98e220ab	"app/src/main/res/font/circularstd_black.ttf"
RECURSO_O_GENERADO	291e4d274be1ab2f14833a6414a285ed445ac58a	"app/src/main/res/font/circularstd_bold.ttf"
RECURSO_O_GENERADO	c55d6a6ba09d8e7de941b5c897a4f46b80655c24	"app/src/main/res/font/circularstd_book.ttf"
RECURSO_O_GENERADO	4b50d1ef9b3c01504a6ef5c75a6d0c1164630339	"app/src/main/res/font/circularstd_medium.ttf"
TEXTO_TECNICO	70b24c277ce01d3d063cf3d4497be29d763e0294	"app/src/main/res/layout/activity_main.xml"
TEXTO_TECNICO	a467bc9157540e307c56bc8c36dd0b95fea12ef9	"app/src/main/res/layout/fragment_about.xml"
TEXTO_TECNICO	df93a37658334b3aeeccd3589a24b1180d8c0d91	"app/src/main/res/layout/fragment_dashboard.xml"
TEXTO_TECNICO	116ba4a9c0f5916e0d69a4bf0611765943831053	"app/src/main/res/layout/fragment_evolution.xml"
TEXTO_TECNICO	c3c926781d72e866d8ab54041a8c2d7ba7f6a8f8	"app/src/main/res/layout/fragment_generation.xml"
TEXTO_TECNICO	61eee2cda1d836313060f785dc32df2523d3791e	"app/src/main/res/layout/fragment_home.xml"
TEXTO_TECNICO	b8b4003b5171de6d0e0bc11a086cc9fe2d14ee87	"app/src/main/res/layout/fragment_moves.xml"
TEXTO_TECNICO	c7a611a1052dd5e125e6648fdd44c0fc9c9a2412	"app/src/main/res/layout/fragment_news_detail.xml"
TEXTO_TECNICO	76ffc0956e14ef0d1b5cf5373dbc9d20f7b0c518	"app/src/main/res/layout/fragment_pokedex.xml"
TEXTO_TECNICO	aa467b463ba3a8094d1cd670061a111c275068f1	"app/src/main/res/layout/fragment_search.xml"
TEXTO_TECNICO	be45e501a2acaa09bd622302f8f73add9e1ef4bc	"app/src/main/res/layout/fragment_stats.xml"
TEXTO_TECNICO	f8929ef2523daea6c23f71fc4814553b0888ad25	"app/src/main/res/layout/item_generation.xml"
TEXTO_TECNICO	aceeefa1e16d663766363bcefe02b4b71b5ae4f4	"app/src/main/res/layout/item_menu.xml"
TEXTO_TECNICO	0d26e25d79e83f4487c46aaf016e4da0b73c1b39	"app/src/main/res/layout/item_news.xml"
TEXTO_TECNICO	20801dc735022d945ded499476b71e90a2d717dc	"app/src/main/res/layout/item_pokemon.xml"
TEXTO_TECNICO	b82712ca1163959ad7eac9d4afe0ec81a25915bb	"app/src/main/res/menu/menu_pokedex.xml"
TEXTO_TECNICO	036d09bc5fd523323794379703c4a111d1e28a04	"app/src/main/res/mipmap-anydpi-v26/ic_launcher.xml"
TEXTO_TECNICO	036d09bc5fd523323794379703c4a111d1e28a04	"app/src/main/res/mipmap-anydpi-v26/ic_launcher_round.xml"
RECURSO_O_GENERADO	28c796460bb85cdb8187bca9f3f74c49a99d0bcd	"app/src/main/res/mipmap-hdpi/ic_launcher.png"
RECURSO_O_GENERADO	bf104fd8ab217ab1764b0a09efcf3e888b9635d5	"app/src/main/res/mipmap-hdpi/ic_launcher_foreground.png"
RECURSO_O_GENERADO	5f092dbd82cb5ffe34923d86bfea1417df6dffd3	"app/src/main/res/mipmap-hdpi/ic_launcher_round.png"
RECURSO_O_GENERADO	9e5957029eed16de85552c81abd56869d69d20b7	"app/src/main/res/mipmap-mdpi/ic_launcher.png"
RECURSO_O_GENERADO	c6065befcd43b13f26dab3f08a6521b47123121d	"app/src/main/res/mipmap-mdpi/ic_launcher_foreground.png"
RECURSO_O_GENERADO	3c0ace4899ad09036eae8489514fac4ec43e6f35	"app/src/main/res/mipmap-mdpi/ic_launcher_round.png"
RECURSO_O_GENERADO	f0aa9a1e5f435afda82172113933296433e6ab2c	"app/src/main/res/mipmap-xhdpi/ic_launcher.png"
RECURSO_O_GENERADO	403d082f3e27745bfc67d7b69b55c27496aadd65	"app/src/main/res/mipmap-xhdpi/ic_launcher_foreground.png"
RECURSO_O_GENERADO	0074c21da72adb0c0da998975bfe0ec08bdd5b24	"app/src/main/res/mipmap-xhdpi/ic_launcher_round.png"
RECURSO_O_GENERADO	72ab64fcac2e380dfeb16f5d50adde6db97c8fff	"app/src/main/res/mipmap-xxhdpi/ic_launcher.png"
RECURSO_O_GENERADO	139fb761b1eca6083d97efb3dff9b0137e944c3e	"app/src/main/res/mipmap-xxhdpi/ic_launcher_foreground.png"
RECURSO_O_GENERADO	6f1fb96d9365c9ffe5cd63075dbf36daf2e73ae5	"app/src/main/res/mipmap-xxhdpi/ic_launcher_round.png"
RECURSO_O_GENERADO	71bc05f2bcca3dfa5d2d06df9cbc97aba2ece63a	"app/src/main/res/mipmap-xxxhdpi/ic_launcher.png"
RECURSO_O_GENERADO	f3984bd13530f220c3f7edc64fc540c1f42a39b7	"app/src/main/res/mipmap-xxxhdpi/ic_launcher_foreground.png"
RECURSO_O_GENERADO	cb05e3598a5627737912473c6f599ce4f93c7efa	"app/src/main/res/mipmap-xxxhdpi/ic_launcher_round.png"
TEXTO_TECNICO	4e71fed340b9d4c9f172a720436c3c512fac3ef5	"app/src/main/res/navigation/mobile_navigation.xml"
TEXTO_TECNICO	a1b7c1da515e01a635c0638da89244b6b40ae3a3	"app/src/main/res/transition/image_shared_element_transition.xml"
TEXTO_TECNICO	838c1a5813a163dfd0b0e72a93c6fdd3960f4422	"app/src/main/res/values/colors.xml"
TEXTO_TECNICO	965aa37960f87db172b9715d9b54291eb93d48ec	"app/src/main/res/values/dimens.xml"
TEXTO_TECNICO	c5d5899fdf0a1b144bf341b29e0c66ba50bbcedd	"app/src/main/res/values/ic_launcher_background.xml"
TEXTO_TECNICO	3fc4d8995456658c32f3cfb2cdac534bbfb0b582	"app/src/main/res/values/strings.xml"
TEXTO_TECNICO	7ba532eea785c0ae9503865a91d083a81aaa765e	"app/src/main/res/values/styles.xml"
TEXTO_TECNICO	61835e537bda30279caa7d849d2289809378956d	"app/src/test/java/dev/marcosfarias/pokedex/DashboardViewModelTest.kt"
TEXTO_TECNICO	bafd29ce248dd5b870efaacc814d507973f40f8a	"app/src/test/java/dev/marcosfarias/pokedex/GenerationViewModelTest.kt"
TEXTO_TECNICO	f1d5998e00fd0ff11cf4ac7b981b268d0364e3fb	"app/src/test/java/dev/marcosfarias/pokedex/HomeViewModelTest.kt"
TEXTO_TECNICO	12fbe35bf11360c6cdf959c4f30b95c94715f74b	"app/src/test/java/dev/marcosfarias/pokedex/PokedexViewModelTest.kt"
TEXTO_TECNICO	65424c2b33eac0d37fab0d6733aa7fd922e9c9ff	"build.gradle.kts"
DOCUMENTO	8efb265095a355dfc7acc5ef1c84084493e4e344	"contributing.md"
TEXTO_TECNICO	defc372550254918b0c4059d4bb2005cfda6c156	"gradle.properties"
RECURSO_O_GENERADO	f6b961fd5a86aa5fbfe90f707c3138408be7c718	"gradle/wrapper/gradle-wrapper.jar"
TEXTO_TECNICO	91e807cc0131d82097e59c8304e272424e6795be	"gradle/wrapper/gradle-wrapper.properties"
OTRO	cccdd3d517fc5249beaefa600691cf150f2fa3e6	"gradlew"
TEXTO_TECNICO	e95643d6a2ca62258464e83c72f5156dc941c609	"gradlew.bat"
TEXTO_TECNICO	9c71e039d3acc285336380a440a24bfc7b314270	"install-git-hook.gradle"
TEXTO_TECNICO	9633e8bf879a0bb28fe700b8cb47780020b0975c	"ktlint.gradle.kts"
OTRO	04c346741689c98cd2fce3cf10c386e8440bb6a4	"pre-commit"
RECURSO_O_GENERADO	1944701525dfa58527026c03af86f2933c027800	"screenshots/google-play-badge.png"
RECURSO_O_GENERADO	b88a4d2f7902dd4776f0a4f90152e6668007e74a	"screenshots/home.png"
RECURSO_O_GENERADO	790824d1930d7071e1d0c3b76a5497f83e17e00c	"screenshots/kotlin.png"
RECURSO_O_GENERADO	48a8f283ffbf9c6f42bd36c16683e295a8b02142	"screenshots/news-detail.png"
RECURSO_O_GENERADO	845039af679422a47f2c841a2bd1f8ad40295d28	"screenshots/pokedex-fab-generation.png"
RECURSO_O_GENERADO	08097b5eb3f694bb9213b9b254b444b4930228fe	"screenshots/pokedex-fab-search.png"
RECURSO_O_GENERADO	b55db8e91604e27df184d67f90b75377f3ae6847	"screenshots/pokedex-fab.png"
RECURSO_O_GENERADO	39fe5c088e847d6745181db8bab1cf9e3bab3d54	"screenshots/pokedex.png"
RECURSO_O_GENERADO	80ce76e68499a3e7c9c854638fad4f5543c62bd2	"screenshots/pokemon-info-about.png"
RECURSO_O_GENERADO	1855004a149dcdbe6889d834ebaea37f2590b652	"screenshots/pokemon-info-base-stats.png"
RECURSO_O_GENERADO	6d2e86961845fe0100569b35eb37ab1b8a0782ed	"screenshots/pokemon-info-evolution.png"
TEXTO_TECNICO	6285ec576302c8be986c778357ad29b6cc9f92b2	"settings.gradle.kts"
```
</details>
