package defpackage;

import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nz implements ut5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ nz(byte b) {
        this.q = b;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        int i = 0;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                hzi hziVarL = wpa.l((ci7) obj);
                int iOrdinal = ((eh7) obj2).ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        qp3.c();
                        return null;
                    }
                    i = 1;
                }
                hziVarL.setLayoutDirection(i);
                return woiVar;
            case 1:
                wpa.l((ci7) obj).setUpdateBlock((gt5) obj2);
                return woiVar;
            case 2:
                wpa.l((ci7) obj).setReleaseBlock((gt5) obj2);
                return woiVar;
            case 3:
                wpa.l((ci7) obj).setModifier((sr9) obj2);
                return woiVar;
            case 4:
                wpa.l((ci7) obj).setDensity((w04) obj2);
                return woiVar;
            case 5:
                wpa.l((ci7) obj).setLifecycleOwner((ns7) obj2);
                return woiVar;
            case 6:
                wpa.l((ci7) obj).setSavedStateRegistryOwner((cnd) obj2);
                return woiVar;
            case 7:
                return (g63) obj2;
            case 8:
                long j = ((a57) obj).a;
                int i2 = (int) (j >> 32);
                int i3 = (int) (j & 4294967295L);
                if (((i2 >= 0 ? 1 : 0) & (i3 >= 0 ? 1 : 0)) == 0) {
                    l17.a("width(" + i2 + ") and height(" + i3 + ") must be >= 0");
                }
                return new g63(h63.h(i2, i2, i3, i3));
            case 9:
                ((Integer) obj2).getClass();
                m20.h(nal.K(1), (uu5) obj);
                return woiVar;
            case 10:
                ((Integer) obj2).getClass();
                m20.f(nal.K(1), (uu5) obj);
                return woiVar;
            case 11:
                ((Integer) obj).intValue();
                hf0 hf0Var = (hf0) obj2;
                hf0Var.getClass();
                return hf0Var.b;
            case 12:
                CharSequence charSequence = (CharSequence) obj;
                int iIntValue = ((Integer) obj2).intValue();
                charSequence.getClass();
                return Character.valueOf(charSequence.charAt(iIntValue));
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((Integer) obj).intValue();
                hf0 hf0Var2 = (hf0) obj2;
                hf0Var2.getClass();
                return hf0Var2.b;
            case 14:
                ((Integer) obj2).getClass();
                hoe.m(nal.K(1), (uu5) obj);
                return woiVar;
            case 15:
                ((Float) obj2).floatValue();
                ((jmb) obj).a();
                return woiVar;
            case 16:
                ((pn4) obj).d = (vx5) obj2;
                return woiVar;
            case 17:
                ((pn4) obj).e = (tm) obj2;
                return woiVar;
            case 18:
                qo6 qo6Var = (qo6) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                qo6Var.getClass();
                return Character.valueOf(qo6Var.a.charAt(iIntValue2));
            case 19:
                s7g s7gVar = (s7g) obj2;
                ((bkd) obj).getClass();
                s7gVar.getClass();
                return ql2.f1(bn1.N(Boolean.valueOf(s7gVar.b)), s7gVar.c);
            case 20:
                ((Integer) obj2).getClass();
                hz1.t(nal.K(1), (uu5) obj);
                return woiVar;
            case 21:
                ((Integer) obj2).getClass();
                jz1.c(nal.K(1), (uu5) obj);
                return woiVar;
            case 22:
                uu5 uu5Var = (uu5) obj;
                ((Integer) obj2).getClass();
                uu5Var.i0(1493219817);
                WeakHashMap weakHashMap = mak.w;
                du7 du7Var = new du7(e9e.j(uu5Var).l, 48);
                uu5Var.r(false);
                return du7Var;
            case 23:
                ((qn4) obj).a = (vx5) obj2;
                return woiVar;
            case 24:
                ((qn4) obj).b = (ym2) obj2;
                return woiVar;
            case 25:
                wj2 wj2Var = (wj2) obj2;
                ((bkd) obj).getClass();
                wj2Var.getClass();
                return Float.valueOf(wj2Var.t.h());
            case 26:
                ((rn4) obj).d = (vx5) obj2;
                return woiVar;
            case 27:
                ((rn4) obj).f = ((qm) obj2).a;
                return woiVar;
            case 28:
                ((rn4) obj).e = ((sm) obj2).a;
                return woiVar;
            default:
                String str = (String) obj;
                wb3 wb3Var = (wb3) obj2;
                str.getClass();
                wb3Var.getClass();
                if (str.length() == 0) {
                    return wb3Var.toString();
                }
                return str + ", " + wb3Var;
        }
    }

    public /* synthetic */ nz(int i, byte b) {
        this.q = b;
    }
}
