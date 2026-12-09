package defpackage;

import android.content.ClipData;
import android.content.ClipDescription;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.glance.appwidget.UnmanagedSessionReceiver;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class okb implements nkb, qnb, bqd, f27, fzf, fnd, aod {
    public static okb t;
    public final /* synthetic */ byte q;

    public /* synthetic */ okb(byte b) {
        this.q = b;
    }

    public static dad h(int i, xh9 xh9Var, byte[] bArr) {
        mhk.a(bArr.length, 0L, i);
        return new dad(i, xh9Var, bArr);
    }

    public static Typeface i(String str, po5 po5Var, int i) {
        if (i == 0 && e77.i(po5Var, po5.x) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        int iG = hoe.G(i, po5Var);
        return (str == null || str.length() == 0) ? Typeface.defaultFromStyle(iG) : Typeface.create(str, iG);
    }

    public static fge j(tge tgeVar) {
        Object next;
        tgeVar.getClass();
        ws4 ws4Var = fge.E;
        g2 g2VarE = tb2.e(ws4Var, ws4Var);
        while (g2VarE.hasNext()) {
            next = g2VarE.next();
            if (((fge) next).q == tgeVar) {
                return (fge) next;
            }
        }
        next = null;
        return (fge) next;
    }

    public static iyc l(String str) {
        Object next;
        ws4 ws4Var = iyc.C;
        g2 g2VarE = tb2.e(ws4Var, ws4Var);
        while (g2VarE.hasNext()) {
            next = g2VarE.next();
            if (((iyc) next).q.equalsIgnoreCase(str)) {
                return (iyc) next;
            }
        }
        next = null;
        return (iyc) next;
    }

    public static ywf m(String str) {
        Object next;
        ws4 ws4Var = ywf.w;
        g2 g2VarE = tb2.e(ws4Var, ws4Var);
        do {
            if (!g2VarE.hasNext()) {
                next = null;
                break;
            }
            next = g2VarE.next();
        } while (!((ywf) next).q.equals(str));
        ywf ywfVar = (ywf) next;
        return ywfVar == null ? ywf.u : ywfVar;
    }

    public static void n(int i) {
        synchronized (UnmanagedSessionReceiver.a) {
            if (UnmanagedSessionReceiver.b.get(Integer.valueOf(i)) != null) {
                throw new ClassCastException();
            }
        }
    }

    @Override // defpackage.nkb
    public final Typeface a(int i, po5 po5Var) {
        return i(null, po5Var, i);
    }

    @Override // defpackage.aod
    public final wv7 b(int i, int i2, CharSequence charSequence) {
        int iZ;
        int i3 = i + 3;
        if (i3 >= charSequence.length() || charSequence.charAt(i + 1) != '/' || charSequence.charAt(i + 2) != '/') {
            return null;
        }
        int i4 = -1;
        int i5 = -1;
        for (int i6 = i - 1; i6 >= i2; i6--) {
            char cCharAt = charSequence.charAt(i6);
            if ((cCharAt < 'A' || cCharAt > 'Z') && (cCharAt < 'a' || cCharAt > 'z')) {
                if (cCharAt < '0' || cCharAt > '9') {
                    if (cCharAt != '+' && cCharAt != '-' && cCharAt != '.') {
                        break;
                    }
                } else {
                    i5 = i6;
                }
            } else {
                i4 = i6;
            }
        }
        if (i4 > 0 && i4 - 1 == i5) {
            i4 = -1;
        }
        if (i4 == -1 || (iZ = aab.Z(charSequence, i3)) == -1) {
            return null;
        }
        return new wv7(yv7.q, i4, iZ + 1);
    }

    @Override // defpackage.fnd
    public final Object c(Object obj) {
        switch (this.q) {
            case 22:
                List list = (List) obj;
                Object obj2 = list.get(0);
                obj2.getClass();
                int iIntValue = ((Integer) obj2).intValue();
                Object obj3 = list.get(1);
                obj3.getClass();
                int iIntValue2 = ((Integer) obj3).intValue();
                Object obj4 = list.get(2);
                obj4.getClass();
                int iIntValue3 = ((Integer) obj4).intValue();
                pw7 pw7VarW = bn1.w();
                int i = 3;
                while (true) {
                    int i2 = iIntValue2 + 3;
                    okb okbVar = d6h.i;
                    if (i >= i2) {
                        pw7 pw7VarN = bn1.n(pw7VarW);
                        pw7 pw7VarW2 = bn1.w();
                        while (i < iIntValue2 + iIntValue3 + 3) {
                            pw7VarW2.add(okbVar.c(list.get(i)));
                            i++;
                        }
                        return new joi(iIntValue, pw7VarN, bn1.n(pw7VarW2));
                    }
                    pw7VarW.add(okbVar.c(list.get(i)));
                    i++;
                }
                break;
            default:
                obj.getClass();
                List list2 = (List) obj;
                Object obj5 = list2.get(0);
                obj5.getClass();
                int iIntValue4 = ((Integer) obj5).intValue();
                Object obj6 = list2.get(1);
                obj6.getClass();
                Object obj7 = list2.get(2);
                obj7.getClass();
                String str = (String) obj7;
                Object obj8 = list2.get(3);
                obj8.getClass();
                int iIntValue5 = ((Integer) obj8).intValue();
                Object obj9 = list2.get(4);
                obj9.getClass();
                long jC = ual.c(iIntValue5, ((Integer) obj9).intValue());
                Object obj10 = list2.get(5);
                obj10.getClass();
                int iIntValue6 = ((Integer) obj10).intValue();
                Object obj11 = list2.get(6);
                obj11.getClass();
                long jC2 = ual.c(iIntValue6, ((Integer) obj11).intValue());
                Object obj12 = list2.get(7);
                obj12.getClass();
                return new d6h(iIntValue4, (String) obj6, str, jC, jC2, ((Long) obj12).longValue(), false, 64);
        }
    }

    @Override // defpackage.qnb
    public final long d(long j, long j2, w47 w47Var, eh7 eh7Var) {
        w47Var.getClass();
        eh7Var.getClass();
        return 0L;
    }

    @Override // defpackage.fnd
    public final Object e(bkd bkdVar, Object obj) {
        switch (this.q) {
            case 22:
                joi joiVar = (joi) obj;
                pw7 pw7VarW = bn1.w();
                pw7VarW.add(Integer.valueOf(joiVar.a));
                kzf kzfVar = joiVar.b;
                pw7VarW.add(Integer.valueOf(kzfVar.size()));
                kzf kzfVar2 = joiVar.c;
                pw7VarW.add(Integer.valueOf(kzfVar2.size()));
                w2 w2Var = tl8.q(kzfVar).c;
                int size = w2Var.size();
                int i = 0;
                while (true) {
                    okb okbVar = d6h.i;
                    if (i >= size) {
                        w2 w2Var2 = tl8.q(kzfVar2).c;
                        int size2 = w2Var2.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            pw7VarW.add(okbVar.e(bkdVar, w2Var2.get(i2)));
                        }
                        return bn1.n(pw7VarW);
                    }
                    pw7VarW.add(okbVar.e(bkdVar, w2Var.get(i)));
                    i++;
                }
                break;
            default:
                d6h d6hVar = (d6h) obj;
                Integer numValueOf = Integer.valueOf(d6hVar.a);
                String str = d6hVar.b;
                String str2 = d6hVar.c;
                long j = d6hVar.d;
                int i3 = h5h.c;
                Integer numValueOf2 = Integer.valueOf((int) (j >> 32));
                Integer numValueOf3 = Integer.valueOf((int) (j & 4294967295L));
                long j2 = d6hVar.e;
                return bn1.O(numValueOf, str, str2, numValueOf2, numValueOf3, Integer.valueOf((int) (j2 >> 32)), Integer.valueOf((int) (j2 & 4294967295L)), Long.valueOf(d6hVar.f));
        }
    }

    @Override // defpackage.nkb
    public final Typeface f(aw5 aw5Var, po5 po5Var, int i) {
        String strConcat = aw5Var.x;
        int i2 = po5Var.q / 100;
        if (i2 >= 0 && i2 < 2) {
            strConcat = strConcat.concat("-thin");
        } else if (2 <= i2 && i2 < 4) {
            strConcat = strConcat.concat("-light");
        } else if (i2 != 4) {
            if (i2 == 5) {
                strConcat = strConcat.concat("-medium");
            } else if ((6 > i2 || i2 >= 8) && 8 <= i2 && i2 < 11) {
                strConcat = strConcat.concat("-black");
            }
        }
        Typeface typeface = null;
        if (strConcat.length() != 0) {
            Typeface typefaceI = i(strConcat, po5Var, i);
            if (!e77.i(typefaceI, Typeface.create(Typeface.DEFAULT, hoe.G(i, po5Var))) && !e77.i(typefaceI, i(null, po5Var, i))) {
                typeface = typefaceI;
            }
        }
        return typeface == null ? i(aw5Var.x, po5Var, i) : typeface;
    }

    @Override // defpackage.f27
    public final boolean g(vjk vjkVar, int i, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 25 && (i & 1) != 0) {
            try {
                ((h27) vjkVar.q).l();
                Object objZ = ((h27) vjkVar.q).z();
                objZ.getClass();
                Parcelable parcelable = (Parcelable) objZ;
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("EXTRA_INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e) {
                e.toString();
                return false;
            }
        }
        ClipDescription clipDescriptionT = ((h27) vjkVar.q).t();
        h27 h27Var = (h27) vjkVar.q;
        new ClipData(clipDescriptionT, new ClipData.Item(h27Var.j()));
        h27Var.t();
        h27Var.n();
        if (bundle == null) {
            Bundle bundle2 = Bundle.EMPTY;
        }
        return false;
    }

    @Override // defpackage.fzf
    public final boolean k(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        switch (this.q) {
            case 19:
                b2h b2hVar = (b2h) obj;
                b2h b2hVar2 = (b2h) obj2;
                if (b2hVar != null) {
                    if (b2hVar2 == null) {
                        z = false;
                    } else if (b2hVar.f == b2hVar2.f && b2hVar.g == b2hVar2.g && b2hVar.b == b2hVar2.b && e77.i(b2hVar.c, b2hVar2.c) && e77.i(b2hVar.d, b2hVar2.d) && g63.b(b2hVar.e, b2hVar2.e)) {
                        return true;
                    }
                    return false;
                }
                z = true;
                if (!(z ^ (b2hVar2 == null))) {
                    return true;
                }
                return false;
            default:
                c2h c2hVar = (c2h) obj;
                c2h c2hVar2 = (c2h) obj2;
                if (c2hVar != null) {
                    if (c2hVar2 == null) {
                        z2 = false;
                    } else if (c2hVar.a == c2hVar2.a && e77.i(c2hVar.b, c2hVar2.b) && c2hVar.c == c2hVar2.c && c2hVar.d == c2hVar2.d && c2hVar.e == c2hVar2.e) {
                        return true;
                    }
                    return false;
                }
                z2 = true;
                if (!(z2 ^ (c2hVar2 == null))) {
                    return true;
                }
                return false;
        }
    }

    public void o(View view, Rect rect) {
        DisplayMetrics displayMetrics = view.getResources().getDisplayMetrics();
        rect.set(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
    }

    public boolean p(CharSequence charSequence) {
        return false;
    }

    public void q(nnb nnbVar, int i, int i2) {
    }

    @Override // defpackage.bqd
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override // defpackage.bqd
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
    }
}
