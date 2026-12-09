package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class j46 extends zdl {
    public final String v;
    public final String w;
    public final String x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j46(String str, String str2, String str3) {
        super(str, (byte) 3);
        str.getClass();
        this.v = str;
        this.w = str2;
        this.x = str3;
    }

    @Override // defpackage.zdl
    public final Map a() {
        return jk8.S(new k3b("product_id", this.v), new k3b("base_plan_id", this.w), new k3b("offer_id", this.x));
    }

    @Override // defpackage.zdl
    public final String b() {
        return this.v;
    }
}
