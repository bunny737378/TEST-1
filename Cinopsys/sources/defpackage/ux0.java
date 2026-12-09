package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ux0 {
    public static vx0 a(hqb hqbVar, String str, String str2, String str3) {
        Integer numValueOf;
        String str4;
        hqbVar.getClass();
        gqb gqbVar = hqbVar.u;
        String str5 = hqbVar.t;
        boolean z = true;
        boolean z2 = (str5 == null && gqbVar == null) ? false : true;
        if (str == null && str2 == null && str3 == null) {
            z = false;
        }
        if (!z2 && !z) {
            return null;
        }
        if (gqbVar != null) {
            numValueOf = Integer.valueOf(gqbVar.q);
            str4 = gqbVar.t;
        } else {
            numValueOf = null;
            str4 = null;
        }
        return new vx0(numValueOf, str5, str4, str, str2, str3);
    }

    public final id7 serializer() {
        return tx0.a;
    }
}
