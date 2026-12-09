package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class wrd implements id7 {
    public final String a;
    public final Map b;
    public final gt5 c;
    public final String d = "type";
    public final k9e e;

    public wrd(String str, Map map, gt5 gt5Var) {
        this.a = str;
        this.b = map;
        this.c = gt5Var;
        i9e[] i9eVarArr = new i9e[0];
        if (xcg.X0(str)) {
            ds.i("Blank serial names are prohibited");
            throw null;
        }
        lg2 lg2Var = new lg2(str);
        lg2Var.a(this.d, ocg.b, (12 & 8) == 0);
        this.e = new k9e(str, idg.E, lg2Var.c.size(), ze0.e1(i9eVarArr), lg2Var);
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        tmb tmbVar = jv3Var instanceof tmb ? (tmb) jv3Var : null;
        if (tmbVar == null) {
            throw new o9e("Can only deserialize " + this.a + " from JSON, got: " + r1d.a(jv3Var.getClass()));
        }
        wa7 wa7VarM = tmbVar.m();
        pb7 pb7Var = wa7VarM instanceof pb7 ? (pb7) wa7VarM : null;
        String str = "null";
        gt5 gt5Var = this.c;
        if (pb7Var == null) {
            return gt5Var.j("null");
        }
        Object obj = pb7Var.get(this.d);
        zb7 zb7Var = obj instanceof zb7 ? (zb7) obj : null;
        String strD = zb7Var != null ? zb7Var.d() : null;
        if (strD != null) {
            et5 et5Var = (et5) this.b.get(strD);
            if (et5Var != null) {
                try {
                    return tmbVar.d().a((id7) et5Var.b(), pb7Var);
                } catch (Exception unused) {
                    return gt5Var.j(strD);
                }
            }
            str = strD;
        }
        return gt5Var.j(str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        obj.getClass();
        throw new zca("Serialization is not implemented because it is not needed.");
    }

    @Override // defpackage.id7
    public final i9e e() {
        return this.e;
    }
}
