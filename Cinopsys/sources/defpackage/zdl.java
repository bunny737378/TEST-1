package defpackage;

import android.os.Parcel;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class zdl implements kka, c3d {
    public static final Object t = new Object();
    public static volatile i2d u;
    public String q;

    public zdl(String str, byte b) {
        switch (b) {
            case 3:
                str.getClass();
                this.q = str;
                break;
            case 4:
            default:
                str.getClass();
                this.q = str;
                break;
            case 5:
                this.q = str;
                break;
        }
    }

    public Map a() {
        Map mapSingletonMap = Collections.singletonMap("product_id", b());
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }

    @Override // defpackage.c3d
    public final void accept(Object obj, Object obj2) {
        int i = y9l.k;
        x9l x9lVar = new x9l((jyg) obj2);
        bal balVar = (bal) ((cal) obj).u();
        String str = this.q;
        Parcel parcelG = balVar.g();
        stk.c(parcelG, x9lVar);
        parcelG.writeString(str);
        parcelG.writeString("");
        parcelG.writeString(null);
        balVar.H(parcelG, 11);
    }

    public String b() {
        return this.q;
    }

    public final String c() {
        return this.q;
    }

    @Override // defpackage.kka
    public final String f() {
        return tb2.p(new StringBuilder("expected '"), this.q, '\'');
    }
}
