package defpackage;

import java.util.ArrayList;
import java.util.NoSuchElementException;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public abstract class c2 implements tmb, jv3, h13 {
    public final ArrayList a = new ArrayList();
    public boolean b;
    public final ha7 c;
    public final String d;
    public final oa7 e;

    public c2(ha7 ha7Var, String str) {
        this.c = ha7Var;
        this.d = str;
        this.e = ha7Var.a;
    }

    @Override // defpackage.jv3
    public final byte A() {
        return J(V());
    }

    @Override // defpackage.h13
    public final double B(i9e i9eVar, int i) {
        i9eVar.getClass();
        return L(T(i9eVar, i));
    }

    @Override // defpackage.jv3
    public final short C() {
        return Q(V());
    }

    @Override // defpackage.jv3
    public final float D() {
        return M(V());
    }

    @Override // defpackage.h13
    public final long E(i9e i9eVar, int i) {
        i9eVar.getClass();
        return P(T(i9eVar, i));
    }

    @Override // defpackage.jv3
    public final double F() {
        return L(V());
    }

    public abstract wa7 G(String str);

    public final wa7 H() {
        wa7 wa7VarG;
        String str = (String) ql2.T0(this.a);
        return (str == null || (wa7VarG = G(str)) == null) ? U() : wa7VarG;
    }

    public final boolean I(Object obj) {
        String str = (String) obj;
        str.getClass();
        wa7 wa7VarG = G(str);
        if (!(wa7VarG instanceof zb7)) {
            throw new ua7(zsk.G("Expected " + r1d.a(zb7.class).d() + ", but had " + r1d.a(wa7VarG.getClass()).d() + " as the serialized body of boolean", -1, X(str), null, this.c.a.h ? zsk.N(wa7VarG.toString(), -1).toString() : null));
        }
        zb7 zb7Var = (zb7) wa7VarG;
        try {
            Boolean boolD = xa7.d(zb7Var);
            if (boolD != null) {
                return boolD.booleanValue();
            }
            Y(zb7Var, "boolean", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            Y(zb7Var, "boolean", str);
            throw null;
        }
    }

    public final byte J(Object obj) {
        String str = (String) obj;
        str.getClass();
        wa7 wa7VarG = G(str);
        if (!(wa7VarG instanceof zb7)) {
            throw new ua7(zsk.G("Expected " + r1d.a(zb7.class).d() + ", but had " + r1d.a(wa7VarG.getClass()).d() + " as the serialized body of byte", -1, X(str), null, this.c.a.h ? zsk.N(wa7VarG.toString(), -1).toString() : null));
        }
        zb7 zb7Var = (zb7) wa7VarG;
        try {
            long jI = xa7.i(zb7Var);
            Byte bValueOf = (-128 > jI || jI > 127) ? null : Byte.valueOf((byte) jI);
            if (bValueOf != null) {
                return bValueOf.byteValue();
            }
            Y(zb7Var, "byte", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            Y(zb7Var, "byte", str);
            throw null;
        }
    }

    public final char K(Object obj) {
        String str = (String) obj;
        str.getClass();
        wa7 wa7VarG = G(str);
        if (!(wa7VarG instanceof zb7)) {
            throw new ua7(zsk.G("Expected " + r1d.a(zb7.class).d() + ", but had " + r1d.a(wa7VarG.getClass()).d() + " as the serialized body of char", -1, X(str), null, this.c.a.h ? zsk.N(wa7VarG.toString(), -1).toString() : null));
        }
        zb7 zb7Var = (zb7) wa7VarG;
        try {
            String strD = zb7Var.d();
            strD.getClass();
            int length = strD.length();
            if (length == 0) {
                throw new NoSuchElementException("Char sequence is empty.");
            }
            if (length == 1) {
                return strD.charAt(0);
            }
            throw new IllegalArgumentException("Char sequence has more than one element.");
        } catch (IllegalArgumentException unused) {
            Y(zb7Var, "char", str);
            throw null;
        }
    }

    public final double L(Object obj) {
        String str = (String) obj;
        str.getClass();
        wa7 wa7VarG = G(str);
        boolean z = wa7VarG instanceof zb7;
        ha7 ha7Var = this.c;
        if (!z) {
            throw new ua7(zsk.G("Expected " + r1d.a(zb7.class).d() + ", but had " + r1d.a(wa7VarG.getClass()).d() + " as the serialized body of double", -1, X(str), null, ha7Var.a.h ? zsk.N(wa7VarG.toString(), -1).toString() : null));
        }
        zb7 zb7Var = (zb7) wa7VarG;
        try {
            f17 f17Var = xa7.a;
            double d = Double.parseDouble(zb7Var.d());
            oa7 oa7Var = ha7Var.a;
            if (Math.abs(d) <= Double.MAX_VALUE) {
                return d;
            }
            throw new ua7(zsk.G(zsk.O(Double.valueOf(d), str), -1, null, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", ha7Var.a.h ? zsk.N(H().toString(), -1).toString() : null));
        } catch (IllegalArgumentException unused) {
            Y(zb7Var, "double", str);
            throw null;
        }
    }

    public final float M(Object obj) {
        String str = (String) obj;
        str.getClass();
        wa7 wa7VarG = G(str);
        boolean z = wa7VarG instanceof zb7;
        ha7 ha7Var = this.c;
        if (!z) {
            throw new ua7(zsk.G("Expected " + r1d.a(zb7.class).d() + ", but had " + r1d.a(wa7VarG.getClass()).d() + " as the serialized body of float", -1, X(str), null, ha7Var.a.h ? zsk.N(wa7VarG.toString(), -1).toString() : null));
        }
        zb7 zb7Var = (zb7) wa7VarG;
        try {
            f17 f17Var = xa7.a;
            float f = Float.parseFloat(zb7Var.d());
            oa7 oa7Var = ha7Var.a;
            if (Math.abs(f) <= Float.MAX_VALUE) {
                return f;
            }
            throw new ua7(zsk.G(zsk.O(Float.valueOf(f), str), -1, null, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", ha7Var.a.h ? zsk.N(H().toString(), -1).toString() : null));
        } catch (IllegalArgumentException unused) {
            Y(zb7Var, "float", str);
            throw null;
        }
    }

    public final jv3 N(Object obj, i9e i9eVar) {
        String str = (String) obj;
        str.getClass();
        i9eVar.getClass();
        if (!wbg.a(i9eVar)) {
            this.a.add(str);
            return this;
        }
        wa7 wa7VarG = G(str);
        String strA = i9eVar.a();
        boolean z = wa7VarG instanceof zb7;
        ha7 ha7Var = this.c;
        if (z) {
            return new ta7(dtk.d(ha7Var, ((zb7) wa7VarG).d()), ha7Var);
        }
        throw new ua7(zsk.G("Expected " + r1d.a(zb7.class).d() + ", but had " + r1d.a(wa7VarG.getClass()).d() + " as the serialized body of " + strA, -1, X(str), null, ha7Var.a.h ? zsk.N(wa7VarG.toString(), -1).toString() : null));
    }

    public final int O(Object obj) {
        String str = (String) obj;
        str.getClass();
        wa7 wa7VarG = G(str);
        if (!(wa7VarG instanceof zb7)) {
            throw new ua7(zsk.G("Expected " + r1d.a(zb7.class).d() + ", but had " + r1d.a(wa7VarG.getClass()).d() + " as the serialized body of int", -1, X(str), null, this.c.a.h ? zsk.N(wa7VarG.toString(), -1).toString() : null));
        }
        zb7 zb7Var = (zb7) wa7VarG;
        try {
            long jI = xa7.i(zb7Var);
            Integer numValueOf = (-2147483648L > jI || jI > 2147483647L) ? null : Integer.valueOf((int) jI);
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
            Y(zb7Var, "int", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            Y(zb7Var, "int", str);
            throw null;
        }
    }

    public final long P(Object obj) {
        String str = (String) obj;
        str.getClass();
        wa7 wa7VarG = G(str);
        if (wa7VarG instanceof zb7) {
            zb7 zb7Var = (zb7) wa7VarG;
            try {
                return xa7.i(zb7Var);
            } catch (IllegalArgumentException unused) {
                Y(zb7Var, "long", str);
                throw null;
            }
        }
        throw new ua7(zsk.G("Expected " + r1d.a(zb7.class).d() + ", but had " + r1d.a(wa7VarG.getClass()).d() + " as the serialized body of long", -1, X(str), null, this.c.a.h ? zsk.N(wa7VarG.toString(), -1).toString() : null));
    }

    public final short Q(Object obj) {
        String str = (String) obj;
        str.getClass();
        wa7 wa7VarG = G(str);
        if (!(wa7VarG instanceof zb7)) {
            throw new ua7(zsk.G("Expected " + r1d.a(zb7.class).d() + ", but had " + r1d.a(wa7VarG.getClass()).d() + " as the serialized body of short", -1, X(str), null, this.c.a.h ? zsk.N(wa7VarG.toString(), -1).toString() : null));
        }
        zb7 zb7Var = (zb7) wa7VarG;
        try {
            long jI = xa7.i(zb7Var);
            Short shValueOf = (-32768 > jI || jI > 32767) ? null : Short.valueOf((short) jI);
            if (shValueOf != null) {
                return shValueOf.shortValue();
            }
            Y(zb7Var, "short", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            Y(zb7Var, "short", str);
            throw null;
        }
    }

    public final String R(Object obj) {
        String str = (String) obj;
        str.getClass();
        wa7 wa7VarG = G(str);
        boolean z = wa7VarG instanceof zb7;
        ha7 ha7Var = this.c;
        if (!z) {
            throw new ua7(zsk.G("Expected " + r1d.a(zb7.class).d() + ", but had " + r1d.a(wa7VarG.getClass()).d() + " as the serialized body of string", -1, X(str), null, ha7Var.a.h ? zsk.N(wa7VarG.toString(), -1).toString() : null));
        }
        zb7 zb7Var = (zb7) wa7VarG;
        if (!(zb7Var instanceof jb7)) {
            throw new ua7(zsk.G(lra.p("Expected string value for a non-null key '", str, "', got null literal instead"), -1, X(str), "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.", ha7Var.a.h ? zsk.N(H().toString(), -1).toString() : null));
        }
        jb7 jb7Var = (jb7) zb7Var;
        if (jb7Var.q) {
            return jb7Var.u;
        }
        oa7 oa7Var = ha7Var.a;
        throw new ua7(zsk.G(lra.p("String literal for value of key '", str, "' should be quoted"), -1, X(str), "Use 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON.", ha7Var.a.h ? zsk.N(H().toString(), -1).toString() : null));
    }

    public String S(i9e i9eVar, int i) {
        i9eVar.getClass();
        return i9eVar.g(i);
    }

    public final String T(i9e i9eVar, int i) {
        i9eVar.getClass();
        String strS = S(i9eVar, i);
        strS.getClass();
        return strS;
    }

    public abstract wa7 U();

    public final Object V() {
        ArrayList arrayList = this.a;
        Object objRemove = arrayList.remove(arrayList.size() - 1);
        this.b = true;
        return objRemove;
    }

    public final String W() {
        ArrayList arrayList = this.a;
        return arrayList.isEmpty() ? "$" : ql2.R0(arrayList, ".", "$.", null, null, 60);
    }

    public final String X(String str) {
        str.getClass();
        return W() + '.' + str;
    }

    public final void Y(zb7 zb7Var, String str, String str2) {
        throw new ua7(zsk.G("Failed to parse literal '" + zb7Var + "' as " + (edg.E0(str, "i", false) ? "an " : "a ").concat(str) + " value", -1, X(str2), null, this.c.a.h ? zsk.N(H().toString(), -1).toString() : null));
    }

    @Override // defpackage.h13
    public void a(i9e i9eVar) {
        i9eVar.getClass();
    }

    @Override // defpackage.h13
    public final bm2 b() {
        return this.c.b;
    }

    @Override // defpackage.jv3
    public h13 c(i9e i9eVar) {
        i9eVar.getClass();
        wa7 wa7VarH = H();
        dtk dtkVarE = i9eVar.e();
        boolean zI = e77.i(dtkVarE, idg.F);
        ha7 ha7Var = this.c;
        if (zI || (dtkVarE instanceof umb)) {
            String strA = i9eVar.a();
            if (wa7VarH instanceof ja7) {
                return new lc7(ha7Var, (ja7) wa7VarH);
            }
            throw new ua7(zsk.G("Expected " + r1d.a(ja7.class).d() + ", but had " + r1d.a(wa7VarH.getClass()).d() + " as the serialized body of " + strA, -1, W(), null, ha7Var.a.h ? zsk.N(wa7VarH.toString(), -1).toString() : null));
        }
        boolean zI2 = e77.i(dtkVarE, idg.G);
        ha7 ha7Var2 = this.c;
        if (!zI2) {
            String strA2 = i9eVar.a();
            if (wa7VarH instanceof pb7) {
                return new jc7(ha7Var2, (pb7) wa7VarH, i9eVar, this.d, 16);
            }
            throw new ua7(zsk.G("Expected " + r1d.a(pb7.class).d() + ", but had " + r1d.a(wa7VarH.getClass()).d() + " as the serialized body of " + strA2, -1, W(), null, ha7Var.a.h ? zsk.N(wa7VarH.toString(), -1).toString() : null));
        }
        i9e i9eVarF = nal.f(ha7Var2.b, i9eVar.j(0));
        dtk dtkVarE2 = i9eVarF.e();
        if (!(dtkVarE2 instanceof zqb) && !e77.i(dtkVarE2, n9e.E)) {
            throw zsk.d(i9eVarF);
        }
        String strA3 = i9eVar.a();
        if (wa7VarH instanceof pb7) {
            return new mc7(ha7Var, (pb7) wa7VarH, i9eVar);
        }
        throw new ua7(zsk.G("Expected " + r1d.a(pb7.class).d() + ", but had " + r1d.a(wa7VarH.getClass()).d() + " as the serialized body of " + strA3, -1, W(), null, ha7Var.a.h ? zsk.N(wa7VarH.toString(), -1).toString() : null));
    }

    @Override // defpackage.tmb
    public final ha7 d() {
        return this.c;
    }

    @Override // defpackage.jv3
    public final Object e(id7 id7Var) {
        id7Var.getClass();
        if (!(id7Var instanceof y2)) {
            return id7Var.c(this);
        }
        ha7 ha7Var = this.c;
        oa7 oa7Var = ha7Var.a;
        y2 y2Var = (y2) id7Var;
        String strT = n7b.T(ha7Var, y2Var.e());
        wa7 wa7VarH = H();
        String strA = y2Var.e().a();
        if (wa7VarH instanceof pb7) {
            pb7 pb7Var = (pb7) wa7VarH;
            wa7 wa7Var = (wa7) pb7Var.get(strT);
            try {
                return e9e.B(ha7Var, strT, pb7Var, p7b.N((y2) id7Var, this, wa7Var != null ? xa7.e(xa7.h(wa7Var)) : null));
            } catch (o9e e) {
                String message = e.getMessage();
                message.getClass();
                throw new ua7(zsk.G(message, -1, null, null, ha7Var.a.h ? zsk.N(pb7Var.toString(), -1).toString() : null));
            }
        }
        throw new ua7(zsk.G("Expected " + r1d.a(pb7.class).d() + ", but had " + r1d.a(wa7VarH.getClass()).d() + " as the serialized body of " + strA, -1, W(), null, ha7Var.a.h ? zsk.N(wa7VarH.toString(), -1).toString() : null));
    }

    @Override // defpackage.h13
    public final jv3 f(xqb xqbVar, int i) {
        return N(T(xqbVar, i), xqbVar.j(i));
    }

    @Override // defpackage.tmb
    public final String g() {
        return this.d;
    }

    @Override // defpackage.jv3
    public final boolean h() {
        return I(V());
    }

    @Override // defpackage.jv3
    public final char i() {
        return K(V());
    }

    @Override // defpackage.h13
    public final float j(i9e i9eVar, int i) {
        i9eVar.getClass();
        return M(T(i9eVar, i));
    }

    @Override // defpackage.h13
    public final char l(xqb xqbVar, int i) {
        return K(T(xqbVar, i));
    }

    @Override // defpackage.tmb
    public final wa7 m() {
        return H();
    }

    @Override // defpackage.h13
    public final byte n(xqb xqbVar, int i) {
        return J(T(xqbVar, i));
    }

    @Override // defpackage.h13
    public final String o(i9e i9eVar, int i) {
        i9eVar.getClass();
        return R(T(i9eVar, i));
    }

    @Override // defpackage.jv3
    public final int p() {
        return O(V());
    }

    @Override // defpackage.h13
    public final short q(xqb xqbVar, int i) {
        return Q(T(xqbVar, i));
    }

    @Override // defpackage.jv3
    public final jv3 r(i9e i9eVar) {
        i9eVar.getClass();
        if (ql2.T0(this.a) != null) {
            return N(V(), i9eVar);
        }
        return new ac7(this.c, U(), this.d).r(i9eVar);
    }

    @Override // defpackage.h13
    public final Object s(i9e i9eVar, int i, id7 id7Var, Object obj) {
        i9eVar.getClass();
        id7Var.getClass();
        this.a.add(T(i9eVar, i));
        id7Var.getClass();
        Object objE = e(id7Var);
        if (!this.b) {
            V();
        }
        this.b = false;
        return objE;
    }

    @Override // defpackage.h13
    public final int t(i9e i9eVar, int i) {
        i9eVar.getClass();
        return O(T(i9eVar, i));
    }

    @Override // defpackage.jv3
    public final String u() {
        return R(V());
    }

    @Override // defpackage.jv3
    public final int v(i9e i9eVar) {
        i9eVar.getClass();
        String str = (String) V();
        str.getClass();
        wa7 wa7VarG = G(str);
        String strA = i9eVar.a();
        boolean z = wa7VarG instanceof zb7;
        ha7 ha7Var = this.c;
        if (z) {
            return ual.J(i9eVar, ha7Var, ((zb7) wa7VarG).d(), "");
        }
        throw new ua7(zsk.G("Expected " + r1d.a(zb7.class).d() + ", but had " + r1d.a(wa7VarG.getClass()).d() + " as the serialized body of " + strA, -1, X(str), null, ha7Var.a.h ? zsk.N(wa7VarG.toString(), -1).toString() : null));
    }

    @Override // defpackage.jv3
    public final long w() {
        return P(V());
    }

    @Override // defpackage.jv3
    public boolean x() {
        return !(H() instanceof mb7);
    }

    @Override // defpackage.h13
    public final Object y(i9e i9eVar, int i, id7 id7Var, Object obj) throws JSONException {
        i9eVar.getClass();
        id7Var.getClass();
        String strT = T(i9eVar, i);
        etd etdVar = new etd((Object) this, (Object) id7Var, obj, (byte) 19);
        this.a.add(strT);
        Object objB = etdVar.b();
        if (!this.b) {
            V();
        }
        this.b = false;
        return objB;
    }

    @Override // defpackage.h13
    public final boolean z(i9e i9eVar, int i) {
        i9eVar.getClass();
        return I(T(i9eVar, i));
    }
}
