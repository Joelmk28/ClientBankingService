
package com.jmk.proxy;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.jmk.proxy package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _ListeDesComptes_QNAME = new QName("http://ws.jmk.com/", "ListeDesComptes");
    private final static QName _ListeDesComptesResponse_QNAME = new QName("http://ws.jmk.com/", "ListeDesComptesResponse");
    private final static QName _RecuperationCompte_QNAME = new QName("http://ws.jmk.com/", "RecuperationCompte");
    private final static QName _RecuperationCompteResponse_QNAME = new QName("http://ws.jmk.com/", "RecuperationCompteResponse");
    private final static QName _ConvertionFrancDollars_QNAME = new QName("http://ws.jmk.com/", "convertionFrancDollars");
    private final static QName _ConvertionFrancDollarsResponse_QNAME = new QName("http://ws.jmk.com/", "convertionFrancDollarsResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.jmk.proxy
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ListeDesComptes }
     * 
     */
    public ListeDesComptes createListeDesComptes() {
        return new ListeDesComptes();
    }

    /**
     * Create an instance of {@link ListeDesComptesResponse }
     * 
     */
    public ListeDesComptesResponse createListeDesComptesResponse() {
        return new ListeDesComptesResponse();
    }

    /**
     * Create an instance of {@link RecuperationCompte }
     * 
     */
    public RecuperationCompte createRecuperationCompte() {
        return new RecuperationCompte();
    }

    /**
     * Create an instance of {@link RecuperationCompteResponse }
     * 
     */
    public RecuperationCompteResponse createRecuperationCompteResponse() {
        return new RecuperationCompteResponse();
    }

    /**
     * Create an instance of {@link ConvertionFrancDollars }
     * 
     */
    public ConvertionFrancDollars createConvertionFrancDollars() {
        return new ConvertionFrancDollars();
    }

    /**
     * Create an instance of {@link ConvertionFrancDollarsResponse }
     * 
     */
    public ConvertionFrancDollarsResponse createConvertionFrancDollarsResponse() {
        return new ConvertionFrancDollarsResponse();
    }

    /**
     * Create an instance of {@link Account }
     * 
     */
    public Account createAccount() {
        return new Account();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ListeDesComptes }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ListeDesComptes }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws.jmk.com/", name = "ListeDesComptes")
    public JAXBElement<ListeDesComptes> createListeDesComptes(ListeDesComptes value) {
        return new JAXBElement<ListeDesComptes>(_ListeDesComptes_QNAME, ListeDesComptes.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ListeDesComptesResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ListeDesComptesResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws.jmk.com/", name = "ListeDesComptesResponse")
    public JAXBElement<ListeDesComptesResponse> createListeDesComptesResponse(ListeDesComptesResponse value) {
        return new JAXBElement<ListeDesComptesResponse>(_ListeDesComptesResponse_QNAME, ListeDesComptesResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RecuperationCompte }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link RecuperationCompte }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws.jmk.com/", name = "RecuperationCompte")
    public JAXBElement<RecuperationCompte> createRecuperationCompte(RecuperationCompte value) {
        return new JAXBElement<RecuperationCompte>(_RecuperationCompte_QNAME, RecuperationCompte.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RecuperationCompteResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link RecuperationCompteResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws.jmk.com/", name = "RecuperationCompteResponse")
    public JAXBElement<RecuperationCompteResponse> createRecuperationCompteResponse(RecuperationCompteResponse value) {
        return new JAXBElement<RecuperationCompteResponse>(_RecuperationCompteResponse_QNAME, RecuperationCompteResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConvertionFrancDollars }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConvertionFrancDollars }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws.jmk.com/", name = "convertionFrancDollars")
    public JAXBElement<ConvertionFrancDollars> createConvertionFrancDollars(ConvertionFrancDollars value) {
        return new JAXBElement<ConvertionFrancDollars>(_ConvertionFrancDollars_QNAME, ConvertionFrancDollars.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConvertionFrancDollarsResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConvertionFrancDollarsResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws.jmk.com/", name = "convertionFrancDollarsResponse")
    public JAXBElement<ConvertionFrancDollarsResponse> createConvertionFrancDollarsResponse(ConvertionFrancDollarsResponse value) {
        return new JAXBElement<ConvertionFrancDollarsResponse>(_ConvertionFrancDollarsResponse_QNAME, ConvertionFrancDollarsResponse.class, null, value);
    }

}
