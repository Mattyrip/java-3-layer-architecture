module domainLayer {
    requires static lombok;
    exports Domain.Models;
    exports Domain.Services;
    exports Domain.Services.Utils;

    requires dataLayer;
    requires bcrypt;
}
