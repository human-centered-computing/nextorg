# NextOrg · Institution unit lifecycle and routing

[English](WORKFLOW.md) · [Türkçe](WORKFLOW.tr.md) · [Module page](../README.md)

The documented development API stores institutions and units. This workflow does not claim a deployed administration UI, membership management, or permission inherited from organizational membership.

![Workflow stages and stop condition](../assets/workflow.en.svg)

## Algorithm

1. **Select the institution and unit.** Use the exact institution and unit identifiers. Validate identity, audience, institution scope and the action-specific role.
2. **Read the record and revision.** Read current state and version. Keep metadata updates separate from activation, deactivation and deletion decisions.
3. **Validate the proposed change.** Reject stale revisions. Permanent deletion requires the matching role, an inactive record and no dependent units.
4. **Show only permitted routing targets.** A dedicated routing reader sees authorized active hierarchy metadata. Inactive ancestors hide descendants. Routing access does not allow management.
5. **Record operation evidence.** Record minimal actor, operation, entity and time evidence; keep feedback text in its owner module and do not disclose personal data.

## Stop conditions

An inactive ancestor suppresses descendant routing. An invalid revision, missing operation role or unresolved scope does not allow a write.

## Proposed acceptance checks

- A stale synthetic update is rejected without changing the record.
- Deactivating an ancestor hides children from the routing reader.
- A routing-only role cannot perform a metadata or state change.

This documentation change is not evidence of a new runtime test or deployment.

## Sources and scope

- Reviewed `main` commit: `fbb1a1713cab653b3757a38092102a5ddbbf0d73`.
- [NextOrg product API notes](../README.md)
- [NextRole](https://github.com/human-centered-computing/nextrole)
