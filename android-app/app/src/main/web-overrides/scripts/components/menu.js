/*                                                                              
 *******************************************************************************
 * PunctuOwlity —                                                              *
 * File: /menu.js                                                              *
 * Purpose: Builds and manages the event-list overflow navigation menu.        *
 * Author: Alysha Pursley                                                      *
 * Copyright: (c) 2026 Alysha Pursley.                                         *
 * License: Proprietary; see LICENSE.txt                                       *
 *******************************************************************************
 */                                                                             

const EVENT_MENU_LINKS = Object.freeze([
  ['My Account / Settings', 'account.html', 'account'],
  ['Case Study', 'case-study.html', 'book'],
  ['All Articles', 'articles.html', 'articles'],
]);
const MENU_ICON_PATHS = Object.freeze({
  menu: 'M3 6h18M3 12h18M3 18h18',
  menuOpen: 'M3 6h18M7 12h10M3 18h18',
  account: 'M20 21v-2a7 7 0 0 0-14 0v2M16 7a4 4 0 1 1-8 0 4 4 0 0 1 8 0',
  book: 'M12 6c-3-2-6-3-10-2v15c4-1 7 0 10 2 3-2 6-3 10-2V4c-4-1-7 0-10 2v15',
  articles: 'M4 4h16v16H4zM8 8h8M8 12h8M8 16h5',
  logout: 'M10 17l5-5-5-5M15 12H3M14 3h6v18h-6',
});
function createMenuIcon(name) {
  const ns = 'http://www.w3.org/2000/svg';
  const svg = document.createElementNS(ns, 'svg');
  const path = document.createElementNS(ns, 'path');
  Object.entries({ viewBox: '0 0 24 24', fill: 'none', stroke: 'currentColor',
    'stroke-width': '2', 'stroke-linecap': 'round', 'stroke-linejoin': 'round',
    'aria-hidden': 'true', focusable: 'false' }).forEach(([key, value]) => svg.setAttribute(key, value));
  path.setAttribute('d', MENU_ICON_PATHS[name]);
  svg.append(path);
  if (name === 'menu') {
    path.setAttribute('class', 'menu-icon-closed');
    const openPath = document.createElementNS(ns, 'path');
    openPath.setAttribute('class', 'menu-icon-open');
    openPath.setAttribute('d', MENU_ICON_PATHS.menuOpen);
    svg.append(openPath);
  }
  return svg;
}
function buildEventMenu() {
  const wrapper = document.createElement('div');
  wrapper.className = 'topbar-menu';
  const button = document.createElement('button');
  button.className = 'menu-button overflow-menu-button';
  button.type = 'button';
  button.setAttribute('aria-expanded', 'false');
  button.setAttribute('aria-label', 'Open account menu');
  button.append(createMenuIcon('menu'));
  const panel = document.createElement('nav');
  panel.className = 'menu-panel';
  panel.id = 'events-menu';
  panel.setAttribute('aria-label', 'Application menu');
  button.setAttribute('aria-controls', panel.id);
  EVENT_MENU_LINKS.forEach(([label, href, icon]) => {
    const link = document.createElement('a');
    link.href = href;
    link.append(createMenuIcon(icon), document.createTextNode(label));
    panel.append(link);
  });
  const logout = document.createElement('button');
  logout.className = 'menu-logout';
  logout.type = 'button';
  logout.append(createMenuIcon('logout'), document.createTextNode('Logout'));
  panel.append(logout);
  wrapper.append(button, panel);
  return wrapper;
}
function initializeMenu(menuRoot) {
  if (!menuRoot) {
    return;
  }
  const menuButton = menuRoot.querySelector('.menu-button');
  const menuPanel = menuRoot.querySelector('.menu-panel');
  function closeMenu() {
    menuRoot.classList.remove('open');
    menuButton.setAttribute('aria-expanded', 'false');
    menuButton.setAttribute('aria-label', 'Open account menu');
    menuPanel.hidden = true;
  }
  // A closed menu must also be absent from keyboard tab order.
  menuPanel.hidden = true;
  menuButton.addEventListener('click', (event) => {
    event.stopPropagation();
    const isOpen = menuRoot.classList.toggle('open');
    menuPanel.hidden = !isOpen;
    menuButton.setAttribute('aria-expanded', String(isOpen));
    menuButton.setAttribute('aria-label', isOpen ? 'Close account menu' : 'Open account menu');
  });
  menuPanel.addEventListener('click', (event) => {
    event.stopPropagation();
  });
  const logout = menuPanel.querySelector('.menu-logout');
  logout.addEventListener('click', () => {
    if (window.PunctuOwlityAndroid) PunctuOwlityAndroid.logout();
    sessionStorage.removeItem(STORAGE_KEYS.authenticated);
    sessionStorage.removeItem(STORAGE_KEYS.authenticatedAt);
    sessionStorage.removeItem(STORAGE_KEYS.currentUsername);
    location.assign('index.html');
  });
  document.addEventListener('click', closeMenu);
  document.addEventListener('keydown', (event) => {
    if (event.key === 'Escape' && menuRoot.classList.contains('open')) {
      closeMenu();
      menuButton.focus();
    }
  });
}
