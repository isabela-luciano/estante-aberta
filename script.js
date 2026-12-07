// Inicializa o AOS apenas se a biblioteca existir na página (evita travar os botões)
if (typeof AOS !== 'undefined') {
    AOS.init();
}

// Controle do botão "Ver descrição completa"
document.addEventListener('DOMContentLoaded', () => {
    const btnToggleDesc = document.getElementById('btnToggleDesc');
    const synopsisWrapper = document.getElementById('synopsisWrapper');

    if (btnToggleDesc && synopsisWrapper) {
        btnToggleDesc.addEventListener('click', () => {
            const isCollapsed = synopsisWrapper.classList.toggle('collapsed');
            const btnText = btnToggleDesc.querySelector('span');
            const btnIcon = btnToggleDesc.querySelector('i');

            if (isCollapsed) {
                btnText.textContent = 'Ver descrição completa';
                btnIcon.className = 'ph ph-caret-down';
                btnToggleDesc.setAttribute('aria-expanded', 'false');
            } else {
                btnText.textContent = 'Ver menos';
                btnIcon.className = 'ph ph-caret-up';
                btnToggleDesc.setAttribute('aria-expanded', 'true');
            }
        });
    }
});