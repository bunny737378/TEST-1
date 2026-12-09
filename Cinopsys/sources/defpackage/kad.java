package defpackage;

import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class kad {
    public static final o83 i;
    public final ha7 a;
    public final o83 b;
    public final ArrayList c;
    public final ArrayList d;
    public final ArrayList e;
    public boolean f;
    public final ArrayList g;
    public byte[] h;

    static {
        o83 o83Var = o83.e;
        i = qt.N("application/x-www-form-urlencoded");
    }

    public kad(ha7 ha7Var, o83 o83Var) {
        ha7Var.getClass();
        this.a = ha7Var;
        this.b = o83Var;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.g = new ArrayList();
    }

    public static void f(kad kadVar, Map map) {
        kadVar.getClass();
        map.getClass();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value == null) {
                ds.g(lra.p("Query map contained null value for key '", str, "'."));
                return;
            }
            kadVar.e(value, str, false);
        }
    }

    public final yr1 a() {
        byte[] bArr = this.h;
        if (bArr != null) {
            return new yr1(bArr, this.b);
        }
        if (this.f) {
            return new yr1(edg.v0(ql2.R0(this.e, "&", null, null, null, 62)), i);
        }
        return null;
    }

    /* JADX WARN: Failed to inline method: tsi.b(int, java.lang.String, java.lang.String):java.lang.String */
    /* JADX WARN: Unknown register number '(r7v5 'i' int)' in method call: tsi.b(int, java.lang.String, java.lang.String):java.lang.String */
    public final void b(String str, Object obj) {
        this.f = true;
        if (obj == null) {
            return;
        }
        this.e.add(tsi.b(6, str, " !\"#$&'()+,/:;<=>?@[\\]^`{|}~") + "=" + tsi.b(6, obj.toString(), " !\"#$&'()+,/:;<=>?@[\\]^`{|}~"));
    }

    public final void c(String str, Object obj) {
        if (obj == null) {
            return;
        }
        lra.A(str, obj.toString(), this.g);
    }

    public final void d(Object obj, String str, boolean z) {
        obj.getClass();
        this.c.add(new iji(str, obj.toString(), Boolean.valueOf(z)));
    }

    /* JADX WARN: Failed to inline method: tsi.b(int, java.lang.String, java.lang.String):java.lang.String */
    /* JADX WARN: Unknown register number '(r7v5 'i' int)' in method call: tsi.b(int, java.lang.String, java.lang.String):java.lang.String */
    public final void e(Object obj, String str, boolean z) {
        str.getClass();
        if (obj == null) {
            return;
        }
        String strA = z ? tsi.a(str, " \"'<>#&=", true, true) : tsi.b(2, str, " !\"#$&'(),/:;<=>?@[]\\^`{|}~");
        String string = obj.toString();
        this.d.add(strA + "=" + (z ? tsi.a(string, " \"'<>#&=", true, true) : tsi.b(2, string, " !\"#$&'(),/:;<=>?@[]\\^`{|}~")));
    }
}
