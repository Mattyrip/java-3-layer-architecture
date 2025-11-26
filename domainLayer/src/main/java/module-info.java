module domainLayer {
    requires static lombok;
    exports Domain.Models;
    exports Domain.Services;

    requires dataLayer;
}
