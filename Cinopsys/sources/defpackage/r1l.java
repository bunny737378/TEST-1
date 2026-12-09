package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class r1l {
    public static final AtomicReference b = new AtomicReference();
    public static final AtomicReference c = new AtomicReference();
    public static final AtomicReference d = new AtomicReference();
    public final j6l a;

    public r1l(j6l j6lVar) {
        this.a = j6lVar;
    }

    public static final String g(String str, String[] strArr, String[] strArr2, AtomicReference atomicReference) {
        String str2;
        ual.p(atomicReference);
        ual.k(strArr.length == strArr2.length);
        for (int i = 0; i < strArr.length; i++) {
            if (Objects.equals(str, strArr[i])) {
                synchronized (atomicReference) {
                    String[] strArr3 = (String[]) atomicReference.get();
                    if (strArr3 == null) {
                        strArr3 = new String[strArr2.length];
                        atomicReference.set(strArr3);
                    }
                    str2 = strArr3[i];
                    if (str2 == null) {
                        str2 = strArr2[i] + '(' + strArr[i] + ')';
                        strArr3[i] = str2;
                    }
                }
                return str2;
            }
        }
        return str;
    }

    public final String a(String str) {
        if (str == null) {
            return null;
        }
        return !this.a.a() ? str : g(str, jn4.n, jn4.k, b);
    }

    public final String b(String str) {
        if (str == null) {
            return null;
        }
        return !this.a.a() ? str : g(str, dbg.d, dbg.c, c);
    }

    public final String c(String str) {
        if (str == null) {
            return null;
        }
        if (this.a.a()) {
            return str.startsWith("_exp_") ? bjb.h(')', "experiment_id(", str) : g(str, d26.g, d26.f, d);
        }
        return str;
    }

    public final String d(itk itkVar) {
        String string;
        j6l j6lVar = this.a;
        if (!j6lVar.a()) {
            return itkVar.toString();
        }
        StringBuilder sb = new StringBuilder("origin=");
        sb.append(itkVar.u);
        sb.append(",name=");
        sb.append(a(itkVar.q));
        sb.append(",params=");
        wsk wskVar = itkVar.t;
        if (wskVar == null) {
            string = null;
        } else {
            string = !j6lVar.a() ? wskVar.q.toString() : e(wskVar.i());
        }
        sb.append(string);
        return sb.toString();
    }

    public final String e(Bundle bundle) {
        String strF;
        if (bundle == null) {
            return null;
        }
        if (!this.a.a()) {
            return bundle.toString();
        }
        StringBuilder sbH = q8k.h("Bundle[{");
        for (String str : bundle.keySet()) {
            if (sbH.length() != 8) {
                sbH.append(", ");
            }
            sbH.append(b(str));
            sbH.append('=');
            Object obj = bundle.get(str);
            if (obj instanceof Bundle) {
                strF = f(new Object[]{obj});
            } else if (obj instanceof Object[]) {
                strF = f((Object[]) obj);
            } else {
                strF = obj instanceof ArrayList ? f(((ArrayList) obj).toArray()) : String.valueOf(obj);
            }
            sbH.append(strF);
        }
        sbH.append("}]");
        return sbH.toString();
    }

    public final String f(Object[] objArr) {
        if (objArr == null) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        for (Object obj : objArr) {
            String strE = obj instanceof Bundle ? e((Bundle) obj) : String.valueOf(obj);
            if (strE != null) {
                if (sb.length() != 1) {
                    sb.append(", ");
                }
                sb.append(strE);
            }
        }
        sb.append(']');
        return sb.toString();
    }
}
