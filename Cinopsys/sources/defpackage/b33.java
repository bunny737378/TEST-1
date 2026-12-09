package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b33 implements id7 {
    public static final b33 a = new b33();
    public static final i9e b = pb7.Companion.serializer().e();

    /* JADX WARN: Code duplicated, block: B:22:0x0038  */
    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        String strD;
        Boolean boolD;
        tmb tmbVar = jv3Var instanceof tmb ? (tmb) jv3Var : null;
        if (tmbVar == null) {
            throw new o9e("ConfigItem can only be deserialized from JSON.");
        }
        wa7 wa7VarM = tmbVar.m();
        pb7 pb7Var = wa7VarM instanceof pb7 ? (pb7) wa7VarM : null;
        if (pb7Var == null) {
            throw new o9e("ConfigItem must be a JSON object, but was: " + wa7VarM + '.');
        }
        Object obj = pb7Var.get("blob_ref");
        zb7 zb7Var = obj instanceof zb7 ? (zb7) obj : null;
        if (zb7Var == null) {
            strD = null;
        } else {
            if (!zb7Var.f()) {
                zb7Var = null;
            }
            if (zb7Var != null) {
                strD = zb7Var.d();
            } else {
                strD = null;
            }
        }
        Object obj2 = pb7Var.get("prefetch");
        zb7 zb7Var2 = obj2 instanceof zb7 ? (zb7) obj2 : null;
        boolean zBooleanValue = (zb7Var2 == null || (boolD = xa7.d(zb7Var2)) == null) ? false : boolD.booleanValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : pb7Var.q.entrySet()) {
            String str = (String) entry.getKey();
            if (!e77.i(str, "blob_ref") && !e77.i(str, "prefetch")) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return new q4d(strD, zBooleanValue, new pb7(linkedHashMap));
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        q4d q4dVar = (q4d) obj;
        q4dVar.getClass();
        cb7 cb7Var = yp4Var instanceof cb7 ? (cb7) yp4Var : null;
        if (cb7Var == null) {
            throw new o9e("ConfigItem can only be serialized to JSON.");
        }
        zi8 zi8Var = new zi8();
        zi8Var.putAll(q4dVar.c);
        String str = q4dVar.a;
        if (str != null) {
        }
        if (q4dVar.b) {
            Boolean bool = Boolean.TRUE;
            f17 f17Var = xa7.a;
            zi8Var.put("prefetch", new jb7(bool, false, null));
        }
        cb7Var.B(new pb7(zi8Var.b()));
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
