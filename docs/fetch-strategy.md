# Fetch, Cascade, and Orphan Removal Strategy — AutoLoc (`fr.ece.autoloc.domain`)

All associations use `FetchType.LAZY` to avoid unnecessary joins, N+1 queries, and accidental eager loading.
- Independent entities (`Agence`, `Employe`, `Vehicule`, `Equipement`, `Client`, `Reservation`) avoid cascading deletes so shared or historical records are not wiped accidentally.
- `Client.reservations` and `Vehicule.maintenances` use `CascadeType.PERSIST` with `orphanRemoval = false`.
- `Reservation.contrat` uses `CascadeType.ALL` on the inverse side (`mappedBy = "reservation"`).
- `Contrat.paiements` uses `CascadeType.ALL` and `orphanRemoval = true` so removing a payment from the collection removes the orphaned row.
