package shop.model;

/** Kontrak dasar item katalog toko. */
public interface CatalogItem {
    String getSku();

    String getName();

    long getPrice();
}