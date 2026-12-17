# Pokemoni (Java OOP Cīņu Spēle)

**Pokemoni** ir Java Swing (`JOptionPane`) balstīta cīņu spēle ar gājienu sistēmu, animētiem GIF attēliem, turnīra režīmu un datu saglabāšanu failā.

## Galvenās funkcijas

* **1v1 Cīņa un Ķeršana:** gājienu cīņas ar parasto uzbrukumu, īpašo uzbrukumu (tērē `MP`), dziedēšanu (`HP` un `MP` atjaunošana), statusa efektiem (piemēram, paralīze) un mēģinājumu noķert pretinieku ar Pokeball.
* **1v1 Turnīrs (3 kārtas):** trīs secīgas cīņas kārtas ar pieaugošu grūtību, `VS`, uzvaras un zaudējuma animācijām.
* **Pokecentrs / Mājas:** pilnībā atjauno `HP`, `MP` un noņem paralīzi visai komandai.
* **Pokemonu izveide un komandas pārvaldība:** jaunu Pokemonu pievienošana (no saraksta vai ar savu nosaukumu), līmeņa paaugstināšana (`attistit()`) un atjaunošana.
* **Datu saglabāšana un ielāde:** komanda, uzvaru skaits un noķerto Pokemonu skaits tiek saglabāti lokālajā failā `pokemoni_dati.dat`, izmantojot `ObjectOutputStream` un `ObjectInputStream`.
* **Mērogoti GIF paneļi:** `MerogotsGifPanelis` attēlo `.gif` failus pielāgotā izmērā, saglabājot animācijas kustību.


## Klases un OOP uzbūve

* **`Pokemons` (abstrakta bāzes klase, `Serializable`):** apraksta kopīgos laukus (`vards`, `treneris`, `limenis`, `dziviba`, `maxDziviba`, `energijaMP`, `maxEnergijaMP`, `paralizets`, `attelaCels`), iekapsulēšanu ar `private` laukiem un `get`/`set` metodēm, kā arī abstraktās un polimorfās metodes.
* **`ElektriskaisP`:** elektriskā tipa apakšklase ar īpašo uzbrukumu *Pērkona šoks* un paralīzes iespēju.
* **`UdensP`:** ūdens tipa apakšklase ar īpašo uzbrukumu *Ūdens lielgabals* un papildu dziedēšanu.
* **`UgunsP`:** uguns tipa apakšklase ar īpašo uzbrukumu *Liesmu trieciens*, apdedzināšanas iespēju un karsto auru.
* **`Pokedatnis`:** galvenā klase ar `main(...)`, lietotāja saskarni, cīņu/turnīra loģiku, `MerogotsGifPanelis` un failu saglabāšanu/ielādi.
