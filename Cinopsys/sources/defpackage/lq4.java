package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class lq4 extends t {
    public static final lq4 A;
    public static final lq4 w;
    public static final lq4 x;
    public static final lq4 y;
    public static final lq4 z;
    public final /* synthetic */ byte v;

    static {
        String str = "/v1/product_entitlement_mapping";
        w = new lq4(str, "get_product_entitlement_mapping", str, (byte) 0);
        String str2 = null;
        x = new lq4("/v1/subscribers/identify", "log_in", str2, (byte) 1);
        y = new lq4("/v1/receipts", "post_receipt", str2, (byte) 2);
        z = new lq4("/v1/subscribers/redeem_purchase", "post_redeem_web_purchase", str2, (byte) 3);
        A = new lq4("/v1/customer/virtual_currencies/spend", "spend_virtual_currencies", str2, (byte) 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lq4(String str, String str2, String str3, byte b) {
        super(str, str2, str3);
        this.v = b;
    }

    @Override // defpackage.t
    public final String f(boolean z2) {
        String str;
        byte b = this.v;
        Object obj = this.q;
        switch (b) {
            case 0:
                return (!z2 || (str = (String) this.u) == null) ? (String) obj : str;
            case 1:
                return (String) obj;
            case 2:
                return (String) obj;
            case 3:
                return (String) obj;
            default:
                return (String) obj;
        }
    }
}
