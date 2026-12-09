package defpackage;

import android.content.Context;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final class pbg extends p4 {
    public static final pbg c = new pbg((byte) 3);
    public static final utf d = utf.a;

    @Override // defpackage.p4
    public final /* bridge */ /* synthetic */ void c(Object obj, uu5 uu5Var) {
        v((ebg) obj, uu5Var, 0);
    }

    @Override // defpackage.p4
    public final wtf k() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.p4
    public final Object o(Context context, int i, la3 la3Var) {
        obg obgVar;
        l7k l7kVar;
        l7k l7kVar2;
        if (la3Var instanceof obg) {
            obgVar = (obg) la3Var;
            int i2 = obgVar.A;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                obgVar.A = i2 - Integer.MIN_VALUE;
            } else {
                obgVar = new obg(this, la3Var);
            }
        } else {
            obgVar = new obg(this, la3Var);
        }
        Object objC = obgVar.y;
        int i3 = obgVar.A;
        jc3 jc3Var = jc3.q;
        if (i3 == 0) {
            d26.N(objC);
            obgVar.x = i;
            obgVar.A = 1;
            objC = l7k.k.c(context, obgVar);
            if (objC != jc3Var) {
            }
            return jc3Var;
        }
        if (i3 == 1) {
            i = obgVar.x;
            d26.N(objC);
        } else {
            if (i3 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l7kVar = obgVar.w;
            l7kVar2 = obgVar.v;
            d26.N(objC);
        }
        String string = l7kVar2.a.getString(R.string.widget_streak_unit);
        string.getClass();
        return new ebg(l7kVar, (g8k) objC, string);
        l7kVar = (l7k) objC;
        i8k i8kVar = (i8k) l7kVar.g.V1.getValue();
        obgVar.v = l7kVar;
        obgVar.w = l7kVar;
        obgVar.x = i;
        obgVar.A = 2;
        objC = i8kVar.a(obgVar);
        if (objC != jc3Var) {
            l7kVar2 = l7kVar;
            String string2 = l7kVar2.a.getString(R.string.widget_streak_unit);
            string2.getClass();
            return new ebg(l7kVar, (g8k) objC, string2);
        }
        return jc3Var;
    }

    public final void v(ebg ebgVar, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        ebgVar.getClass();
        uu5Var.k0(-2072910582);
        int i2 = (uu5Var.g(ebgVar) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            k8k k8kVar = ebgVar.a.b;
            g8k g8kVar = ebgVar.b;
            uu5Var2 = uu5Var;
            k2g.k(a7e.K0(tx5.a), tm.e, ul8.N(-1812016148, new s9(ebgVar, g8kVar, k8kVar, ff4.b(((ff4) uu5Var.k(v13.a)).a) < ((float) ((String.valueOf(g8kVar.a).length() * 14) + 246))), uu5Var), uu5Var2, 384, 0);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nge(this, ebgVar, i, (byte) 21);
        }
    }

    public final void w(int i, int i2, int i3, ym2 ym2Var, uu5 uu5Var, int i4) {
        int i5;
        uu5Var.k0(403239388);
        int i6 = i4 | (uu5Var.e(i) ? 4 : 2) | (uu5Var.g(ym2Var) ? 2048 : 1024);
        if (uu5Var.Y(i6 & 1, (i6 & 1171) != 1170)) {
            i5 = i3;
            lt4.i(new cx(i), null, a7e.d1(tx5.a, i2, i5), 0, new cm2(new vmb(ym2Var, (byte) 9)), uu5Var, 32816, 8);
        } else {
            i5 = i3;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new q38(this, i, i2, i5, ym2Var, i4);
        }
    }
}
