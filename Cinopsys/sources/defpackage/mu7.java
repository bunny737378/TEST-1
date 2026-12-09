package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mu7 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ int u;
    public final /* synthetic */ Object v;

    public /* synthetic */ mu7(int i, int i2, int i3, String str) {
        this.q = (byte) 4;
        this.v = str;
        this.t = i;
        this.u = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        int i;
        byte b = this.q;
        woi woiVar = woi.a;
        int i2 = this.u;
        int i3 = this.t;
        Object obj3 = this.v;
        switch (b) {
            case 0:
                eh7 eh7Var = (eh7) obj3;
                float fFloatValue = ((Float) obj).floatValue();
                float fIntValue = ((Integer) obj2).intValue();
                eh7Var.getClass();
                int iQ = yy1.Q(fFloatValue, fIntValue, i2, eh7Var);
                int i4 = i3 - 1;
                if (iQ > i4) {
                    iQ = i4;
                }
                return Integer.valueOf(iQ);
            case 1:
                ((Integer) obj2).getClass();
                a18.F(i3, nal.K(i2 | 1), (uu5) obj, (sr9) obj3);
                return woiVar;
            case 2:
                ((Integer) obj2).intValue();
                roc.p((snc) obj3, i3, (uu5) obj, nal.K(i2 | 1));
                return woiVar;
            case 3:
                bz1 bz1Var = (bz1) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                    return woiVar;
                }
                xhd xhdVarA = uhd.a(new ee0(6.0f, true, new ds()), xe8.E, uu5Var, 54);
                int iHashCode = Long.hashCode(uu5Var.U);
                scb scbVarM = uu5Var.m();
                pr9 pr9Var = pr9.q;
                sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, xhdVarA);
                tl8.P(akd.x, uu5Var, scbVarM);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF0);
                tn1.a(0, uu5Var, ual.d(ttf.q(pr9Var, (i3 / 2.0f) + 0.0f, (i2 / 2.0f) + 0.0f), 1.5f, ((wl2) uu5Var.k(a73.a)).a, khd.b(2.0f)));
                int iOrdinal = bz1Var.ordinal();
                if (iOrdinal == 0) {
                    i = R.string.share_card_screen_format_story;
                } else if (iOrdinal == 1) {
                    i = R.string.share_card_screen_format_post;
                } else {
                    if (iOrdinal != 2) {
                        qp3.c();
                        return null;
                    }
                    i = R.string.share_card_screen_format_square;
                }
                r4h.b(ual.d0(i, uu5Var), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, h7e.h0(uu5Var), uu5Var, 0, 24960, 110590);
                uu5Var.r(true);
                return woiVar;
            default:
                ((Integer) obj2).getClass();
                z6e.j((String) obj3, i3, i2, (uu5) obj, nal.K(1));
                return woiVar;
        }
    }

    public /* synthetic */ mu7(int i, int i2, Enum r3, byte b) {
        this.q = b;
        this.t = i;
        this.u = i2;
        this.v = r3;
    }

    public /* synthetic */ mu7(int i, sr9 sr9Var, int i2) {
        this.q = (byte) 1;
        this.t = i;
        this.v = sr9Var;
        this.u = i2;
    }

    public /* synthetic */ mu7(snc sncVar, int i, int i2) {
        this.q = (byte) 2;
        this.v = sncVar;
        this.t = i;
        this.u = i2;
    }
}
