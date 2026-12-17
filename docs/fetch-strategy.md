# Fetch and Cascade Strategy — AutoLoc Domain Model

## Core Principles
* **Default to `LAZY`:** Both to-one (`@ManyToOne`, `@OneToOne`) and collection (`@OneToMany`, `@ManyToMany`) associations use `FetchType.LAZY` so queries load only the primary entity unless related data is explicitly needed (via fetch join, query, or DTO mapping inside an active transaction).
* **Targeted Lombok annotations:** Entities use `@Getter`, `@Setter`, `@NoArgsConstructor`, and `@AllArgsConstructor` rather than `@Data` to avoid recursive `toString()`, `equals()`, and `hashCode()` cycles across bidirectional relationships.
* **Lifecycle ownership:** Cascade operations apply only where parent operations should propagate to dependent children; shared or independently managed entities do not cascade deletions.

## Association Summary

| Association | Owning Side | Fetch | Cascade / Orphan Removal | Justification |
| :--- | :--- | :--- | :--- | :--- |
| `Contract` <-> `Payment` | `Payment` (`@ManyToOne`) | `LAZY` | `CascadeType.ALL`, `orphanRemoval = true` on `Contract.payments` | A payment belongs to its contract and has no independent lifecycle; removing a contract or detaching a payment removes it. |
| `Agency` -> `Vehicle` | `Vehicle` (`@ManyToOne`) | `LAZY` | None | Vehicles remain in fleet inventory if an agency record is removed or reassigned. |
| `Agency` -> `Employee` | `Employee` (`@ManyToOne`) | `LAZY` | None | Employees are not deleted automatically when an agency is removed. |
| `Vehicle` <-> `Equipment` | `Vehicle` (`@ManyToMany`, join table `vehicle_equipment`) | `LAZY` | None (use `Set` for collection) | Equipment items can be shared across vehicles and should not be deleted when a vehicle is removed. |
| `Customer` -> `Reservation` | `Reservation` (`@ManyToOne`) | `LAZY` | `PERSIST` | New reservations created with a customer can cascade persist without cascading destructive deletes. |
| `Reservation` -> `Vehicle` | `Reservation` (`@ManyToOne`) | `LAZY` | None | Reservations reference a vehicle; deleting a reservation must not delete the vehicle. |
| `Reservation` <-> `Contract` | `Contract` (`@OneToOne`) | `LAZY` | `ALL` on `Reservation` side | A contract formalizes a reservation and follows its lifecycle when created/updated/removed in this model. |
| `Vehicle` -> `Maintenance` | `Maintenance` (`@ManyToOne`) | `LAZY` | `PERSIST` | Maintenance entries attached to a vehicle can cascade persist while preserving historical records carefully. |
