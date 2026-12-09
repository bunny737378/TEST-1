package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class pq4 extends t {
    public static final pq4 A;
    public static final pq4 B;
    public static final pq4 w;
    public static final pq4 x;
    public static final pq4 y;
    public static final pq4 z;
    public final /* synthetic */ byte v;

    static {
        String str = null;
        w = new pq4("/v1/customercenter/support/create-ticket", "post_create_support_ticket", str, (byte) 0);
        x = new pq4("/v1/diagnostics", "post_diagnostics", str, (byte) 1);
        y = new pq4("/v1/events", "post_paywall_events", str, (byte) 2);
        z = new pq4("/auth/login", "token_login", str, (byte) 3);
        A = new pq4("/auth/revoke", "token_logout", str, (byte) 4);
        B = new pq4("/auth/token", "token_refresh", str, (byte) 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pq4(String str, String str2, String str3, byte b) {
        super(str, str2, str3);
        this.v = b;
    }

    @Override // defpackage.t
    public final String f(boolean z2) {
        switch (this.v) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
        }
        return (String) this.q;
    }

    @Override // defpackage.t
    public final boolean j() {
        switch (this.v) {
            case 3:
            case 4:
            case 5:
                return true;
            default:
                return super.j();
        }
    }
}
