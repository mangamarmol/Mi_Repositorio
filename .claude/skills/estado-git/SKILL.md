---
name: estado-git
description: Estado_Git — muestra el estado del repositorio git del proyecto (git status) y lo resume en español. Usar cuando el usuario pida ver el estado de git, qué ficheros han cambiado o qué hay pendiente de commit.
allowed-tools: Bash(git status:*)
---

# Estado_Git

Muestra el estado actual del repositorio git.

## Pasos

1. Ejecuta en la raíz del proyecto:

   ```bash
   git status
   ```

2. Resume el resultado en español, de forma breve:
   - Rama actual y si va por delante o por detrás del remoto.
   - Ficheros preparados para commit (staged).
   - Ficheros modificados sin preparar.
   - Ficheros nuevos sin seguimiento (untracked).
   - Si no hay cambios, dilo en una línea.

3. No ejecutes ningún otro comando git (add, commit, checkout…) salvo que el usuario lo pida
   expresamente.
