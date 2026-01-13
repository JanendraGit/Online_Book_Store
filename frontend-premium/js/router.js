class Router {
    constructor(routes) {
        this.routes = routes;
        window.addEventListener('hashchange', () => this.handleRoute());
        window.addEventListener('load', () => this.handleRoute());
    }

    navigate(path) {
        window.location.hash = path;
    }

    handleRoute() {
        const hash = window.location.hash.slice(1) || '/';
        
        // Find matching route
        let match = null;
        let params = {};

        for (const route in this.routes) {
            const routeParts = route.split('/');
            const hashParts = hash.split('/');

            if (routeParts.length === hashParts.length) {
                let isMatch = true;
                const currentParams = {};

                for (let i = 0; i < routeParts.length; i++) {
                    if (routeParts[i].startsWith(':')) {
                        currentParams[routeParts[i].slice(1)] = hashParts[i];
                    } else if (routeParts[i] !== hashParts[i]) {
                        isMatch = false;
                        break;
                    }
                }

                if (isMatch) {
                    match = route;
                    params = currentParams;
                    break;
                }
            }
        }

        const renderer = this.routes[match] || this.routes['/404'];
        if (renderer) {
            renderer(params);
            window.scrollTo(0, 0);
        }
    }
}
