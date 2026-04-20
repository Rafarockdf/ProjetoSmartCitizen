# Smart Citizen 🏙️

**Smart Citizen** é uma plataforma inovadora desenvolvida para o Hackathon Tecnogame, focada em transformar a gestão urbana e o engajamento cidadão. O projeto conecta moradores e prefeituras em um ecossistema digital para reportar problemas de zeladoria, monitorar métricas de sustentabilidade e incentivar a economia circular através de gamificação.

---

## 🚀 Status do Desenvolvimento

Estamos na fase final de implementação do MVP (Minimum Viable Product), com os fluxos principais de Cidadão (B2C) e Prefeitura (B2G) totalmente funcionais e integrados.

### ✅ O que já foi implementado:

#### 👤 Módulo Cidadão
- **Onboarding e Cadastro:** Fluxo de 3 etapas para novos usuários.
- **Zeladoria Urbana:** Interface para reportar problemas (buracos, iluminação, lixo) com geolocalização.
- **Coleta e Sustentabilidade:** Sistema de registro de descarte de resíduos com QR Code.
- **Gamificação:** Sistema de pontos e Ranking de usuários mais engajados.
- **Navegação:** Bottom Navigation com abas de Início, Zeladoria, Coleta e Ranking.

#### 🏛️ Módulo Prefeitura (Gestor)
- **Acesso Institucional:** Tela de login específica para gestores via CNPJ.
- **Dashboard de Gestão:** Painel com KPIs em tempo real (Ocorrências pendentes, resolvidas, taxa de resposta).
- **Métricas Detalhadas:** Gráficos de progresso por categoria e relatórios de tonelagem de reciclagem por material.
- **Gestão de Chamados:** Fluxo completo para visualizar, aceitar ou rejeitar reportes da população com alteração de status.
- **Identidade Visual:** Tema "Azul Institucional" diferenciado para o ambiente administrativo.

---

## 🛠️ Tecnologias Utilizadas
- **Linguagem:** Kotlin
- **Interface:** Jetpack Compose (UI Moderna e Declarativa)
- **Arquitetura:** MVVM (Model-View-ViewModel)
- **Componentes:** Material Design 3, Compose Navigation, ViewModels, State Management.

---

## 🏗️ Estrutura do Projeto
- `ui/screens/SmartCitizenScreens.kt`: Contém toda a lógica de telas e navegação do aplicativo.
- `MainViewModel.kt`: Gerencia o estado global, lista de ocorrências e lógica de gamificação.
- `ui/theme/`: Definições de cores (Azul Institucional vs Verde Cidadão) e tipografia.

---

## 🎯 Próximos Passos
1. **Integração com Mapas:** Visualização das ocorrências em um mapa interativo.
2. **Notificações Push:** Alertas reais para o cidadão quando um problema for resolvido pela prefeitura.
3. **Persistência de Dados:** Implementação de banco de dados local (Room) ou backend.

---

**Desenvolvido para o Hackathon Tecnogame - Construindo cidades mais inteligentes e sustentáveis.**
