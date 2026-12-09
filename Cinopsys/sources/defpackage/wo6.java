package defpackage;

import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class wo6 extends ojg implements vt5 {
    public /* synthetic */ ip6 w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ Charset z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wo6(String str, Charset charset, ja3 ja3Var) {
        super(3, ja3Var);
        this.y = str;
        this.z = charset;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        wo6 wo6Var = new wo6(this.y, this.z, (ja3) obj3);
        wo6Var.w = (ip6) obj;
        wo6Var.x = obj2;
        return wo6Var.x(woi.a);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00e5  */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Charset charsetA;
        ip6 ip6Var = this.w;
        Object obj2 = this.x;
        d26.N(obj);
        ff8 ff8Var = yo6.a;
        String str = this.y;
        if (str != null && ip6Var.c.n("Accept-Charset") == null) {
            ff8 ff8Var2 = yo6.a;
            if (v7h.d0(ff8Var2)) {
                StringBuilder sbU = lra.u("Adding Accept-Charset=", str, " to ");
                sbU.append(ip6Var.a);
                ff8Var2.i(sbU.toString());
            }
            ip6Var.c.w("Accept-Charset", str);
        }
        if (!(obj2 instanceof String)) {
            return null;
        }
        o83 o83VarU = ul8.u(ip6Var);
        if (o83VarU != null && !e77.i(o83VarU.c, n83.a().c)) {
            return null;
        }
        String str2 = (String) obj2;
        o83 o83VarA = o83VarU == null ? n83.a() : o83VarU;
        if (o83VarU == null || (charsetA = e93.a(o83VarU)) == null) {
            charsetA = this.z;
        }
        ff8 ff8Var3 = yo6.a;
        if (v7h.d0(ff8Var3)) {
            ff8Var3.i("Sending request body to " + ip6Var.a + " as text/plain with charset " + charsetA);
        }
        int i = e93.a;
        o83VarA.getClass();
        charsetA.getClass();
        String strName = charsetA.name();
        strName.getClass();
        List<la6> list = o83VarA.b;
        int size = list.size();
        if (size == 0) {
            o83VarA = new o83(o83VarA.c, o83VarA.d, o83VarA.a, ql2.g1(list, new la6("charset", strName)));
        } else if (size == 1) {
            la6 la6Var = (la6) list.get(0);
            if (!edg.x0(la6Var.a, "charset", true) || !edg.x0(la6Var.b, strName, true)) {
                o83VarA = new o83(o83VarA.c, o83VarA.d, o83VarA.a, ql2.g1(list, new la6("charset", strName)));
            }
        } else if (list.isEmpty()) {
            o83VarA = new o83(o83VarA.c, o83VarA.d, o83VarA.a, ql2.g1(list, new la6("charset", strName)));
        } else {
            for (la6 la6Var2 : list) {
                if (!edg.x0(la6Var2.a, "charset", true) || !edg.x0(la6Var2.b, strName, true)) {
                }
            }
            o83VarA = new o83(o83VarA.c, o83VarA.d, o83VarA.a, ql2.g1(list, new la6("charset", strName)));
        }
        return new mzg(str2, o83VarA);
    }
}
