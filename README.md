# NextOrg

[English](README.md) · [Deutsch](README.de.md) · [Türkçe](README.tr.md) · [العربية](README.ar.md)

> This private repository is initialized from the Framework specification. Implementation, release and operational readiness require separate review. The original Framework material and history are preserved.
>
> [Source specification](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextOrg/README.md) · [Planning and analysis](https://github.com/human-centered-computing/nextroadmap/tree/main/NextOrg)

> **Localization standard:** English is the canonical, default and fallback language; German, Turkish and Arabic are required selectable translations. Existing additional languages may be retained. See [HCC policy](https://github.com/human-centered-computing/.github/blob/main/POLICIES.md#10-multilingual-and-universal-design).

## Repository and module dependencies

- **Independent product repository:** [NextOrg](https://github.com/human-centered-computing/nextorg)
- [Framework repository catalog](https://github.com/human-centered-computing/nextlife-framework/blob/main/README.md)

**Related modules and repositories (design references; not proof of runtime integration):**

- [NextID](https://github.com/human-centered-computing/nextid) · [Framework specification](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextID/README.md)
- [NextRole](https://github.com/human-centered-computing/nextrole) · [Framework specification](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextRole/README.md)
- [NextPerson](https://github.com/human-centered-computing/next-person) · [Framework specification](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextPerson/README.md)

## Purpose

NextOrg is the NextLife application workspace for organization structures, organizational units, and membership relationships.

## Design and acceptance criteria (proposed)

Specify organizational hierarchy, membership, scope of responsibility and historical changes. Organizational membership alone must not grant unrestricted access.

## Architecture

Application-specific configuration, interfaces, and integrations belong here. Shared open-source Core components should remain independently versioned and be referenced through the central [Core catalog](https://github.com/human-centered-computing/nextlife-framework/blob/main/Core/README.md), rather than copied into this module.

## Existing work

The personal NextLife repository contains an [existing NextOrg app workspace](https://github.com/muratdelen/NextLife/tree/main/apps/NextOrg). It is a reference for later assessment and migration; **its source code and configuration have not been copied here**. Review dependencies, licenses, privacy, and secrets before any migration.

**Status:** Documentation scaffold only; this repository does not yet contain the migrated application implementation.
