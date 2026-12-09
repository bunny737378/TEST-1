package defpackage;

import android.util.Log;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c7a implements gt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ c7a(byte b) {
        this.q = b;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x04cf  */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        tn4 tn4Var;
        tn4 tn4Var2;
        vx5 vx5VarD;
        vx5 vx5VarD2;
        byte b = this.q;
        vx5 vx5Var = null;
        boolean z = false;
        z = false;
        int i = 0;
        int i2 = 1;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                j8e.x((l8e) obj);
                return woiVar;
            case 1:
                return woiVar;
            case 2:
                yk0 yk0Var = (yk0) obj;
                yk0Var.getClass();
                return yk0Var.a;
            case 3:
                qh9 qh9Var = (qh9) obj;
                qh9Var.getClass();
                return qh9Var.a;
            case 4:
                nx4 nx4Var = (nx4) obj;
                nx4Var.getClass();
                return nx4Var.f;
            case 5:
                return Integer.valueOf(((uv4) obj).b.b);
            case 6:
                return Integer.valueOf(((uv4) obj).b.c);
            case 7:
                iq7 iq7Var = (iq7) obj;
                iq7Var.getClass();
                jq7 jq7Var = iq7Var.a;
                if (jq7Var.v) {
                    tkb tkbVar = jq7Var.u;
                    qgk youtubePlayer$core_release = jq7Var.getWebViewYouTubePlayer$core_release().getYoutubePlayer$core_release();
                    tkbVar.getClass();
                    youtubePlayer$core_release.getClass();
                    String str = tkbVar.d;
                    if (str != null) {
                        boolean z2 = tkbVar.b;
                        wkb wkbVar = tkbVar.c;
                        wkb wkbVar2 = wkb.u;
                        if (z2) {
                            if (wkbVar == wkbVar2) {
                                boolean z3 = tkbVar.a;
                                float f = tkbVar.e;
                                if (z3) {
                                    ((wgk) youtubePlayer$core_release).c(f, str);
                                } else {
                                    wgk wgkVar = (wgk) youtubePlayer$core_release;
                                    wgkVar.b(wgkVar.a, "cueVideo", str, Float.valueOf(f));
                                }
                            }
                        } else if (wkbVar == wkbVar2) {
                            wgk wgkVar2 = (wgk) youtubePlayer$core_release;
                            wgkVar2.b(wgkVar2.a, "cueVideo", str, Float.valueOf(tkbVar.e));
                        }
                        tkbVar.c = null;
                    }
                } else {
                    jq7Var.w.b();
                }
                return woiVar;
            case 8:
                ((iq7) obj).getClass();
                return woiVar;
            case 9:
                ((l8e) obj).getClass();
                return woiVar;
            case 10:
                ((Long) obj).getClass();
                return woiVar;
            case 11:
                ux5 ux5Var = (ux5) obj;
                if ((ux5Var instanceof u8k) || (ux5Var instanceof nb6) || (ux5Var instanceof nb3)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 12:
                on4 on4Var = (on4) obj;
                boolean z4 = on4Var instanceof vn4;
                if (z4) {
                    vn4 vn4Var = (vn4) on4Var;
                    ArrayList arrayList = vn4Var.c;
                    pn4 pn4Var = new pn4();
                    vl2.x0(pn4Var.c, arrayList);
                    pn4Var.e = vn4Var.d;
                    pn4Var.d = vn4Var.e;
                    arrayList.clear();
                    arrayList.add(pn4Var);
                    vn4Var.d = tm.d;
                }
                if (z4 || (on4Var instanceof yn4) || !on4Var.b().b(new c7a((byte) 13))) {
                    return on4Var;
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                vx5 vx5VarB = on4Var.b();
                boolean zB = vx5VarB.b(tw.J);
                vx5 vx5Var2 = tx5.a;
                k3b k3bVar = zB ? (k3b) vx5VarB.a(av6.K, new k3b(null, vx5Var2)) : new k3b(null, vx5VarB);
                d21 d21Var = (d21) k3bVar.q;
                vx5 vx5Var3 = (vx5) k3bVar.t;
                if (d21Var == null) {
                    tn4Var = null;
                } else if (d21Var instanceof c21) {
                    tn4Var = new tn4();
                    tn4Var.a = a7e.K0(vx5Var2);
                    tn4Var.b = ((c21) d21Var).a;
                    tn4Var.e = 2;
                    tn4Var.c = null;
                    tn4Var.d = null;
                } else {
                    if (!(d21Var instanceof b21)) {
                        qp3.c();
                        return null;
                    }
                    arrayList3.add(d21Var);
                    tn4Var = null;
                }
                if (((Number) vx5Var3.a(new dp7((byte) 17), 0)).intValue() > 1) {
                    Log.w("GlanceAppWidget", "More than one clickable defined on the same GlanceModifier, only the last one will be used.");
                }
                k3b k3bVar2 = vx5Var3.b(tw.K) ? (k3b) vx5Var3.a(av6.L, new k3b(null, vx5Var2)) : new k3b(null, vx5Var3);
                le leVar = (le) k3bVar2.q;
                vx5 vx5Var4 = (vx5) k3bVar2.t;
                arrayList2.add(leVar);
                if (leVar != null) {
                    cx cxVar = new cx(R.drawable.glance_ripple);
                    tn4Var2 = new tn4();
                    tn4Var2.a = a7e.K0(vx5Var2);
                    tn4Var2.b = cxVar;
                } else {
                    tn4Var2 = null;
                }
                u25 u25Var = vx5Var4.b(new c7a((byte) 11)) ? (u25) vx5Var4.a(new dp7((byte) 18), new u25(vx5Var, 3)) : new u25(vx5Var4, i2);
                vx5 vx5Var5 = u25Var.a;
                vx5 vx5Var6 = u25Var.b;
                arrayList2.add(vx5Var5);
                arrayList3.add(a7e.K0(vx5Var6));
                pn4 pn4Var2 = new pn4();
                int size = arrayList2.size();
                int i3 = 0;
                vx5 vx5Var7 = vx5Var2;
                while (i3 < size) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    vx5 vx5Var8 = (vx5) obj2;
                    if (vx5Var8 != null && (vx5VarD2 = vx5Var7.d(vx5Var8)) != null) {
                        vx5Var7 = vx5VarD2;
                    }
                }
                pn4Var2.d = vx5Var7;
                int size2 = arrayList3.size();
                while (i < size2) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    vx5 vx5Var9 = (vx5) obj3;
                    if (vx5Var9 != null && (vx5VarD = vx5Var2.d(vx5Var9)) != null) {
                        vx5Var2 = vx5VarD;
                    }
                }
                on4Var.c(vx5Var2);
                ArrayList arrayList4 = pn4Var2.c;
                if (tn4Var != null) {
                    arrayList4.add(tn4Var);
                }
                arrayList4.add(on4Var);
                if (tn4Var2 == null) {
                    return pn4Var2;
                }
                arrayList4.add(tn4Var2);
                return pn4Var2;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ux5 ux5Var2 = (ux5) obj;
                if ((ux5Var2 instanceof c21) || (ux5Var2 instanceof le)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 14:
                bea beaVar = (bea) obj;
                beaVar.getClass();
                return Long.valueOf(beaVar.a);
            case 15:
                ((n00) obj).getClass();
                return rn3.e0(qr4.f(ayc.o0(200, 0, null, 6), 0.0f, 2), qr4.g(ayc.o0(200, 0, null, 6), 0.0f, 2));
            case 16:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                return entry.getKey() + ":" + entry.getValue();
            case 17:
                String str2 = (String) obj;
                str2.getClass();
                String strQuote = Pattern.quote(str2);
                strQuote.getClass();
                return strQuote;
            case 18:
                ol8 ol8Var = (ol8) obj;
                ol8Var.getClass();
                return bjb.p(xcg.x1(1, ol8Var.c()), edg.A0(ol8Var.c().length() - 1, "*"));
            case 19:
                ((l8e) obj).getClass();
                return woiVar;
            case 20:
                qti qtiVar = (qti) obj;
                qtiVar.getClass();
                return Long.valueOf(qtiVar.a);
            case 21:
                ((ph4) obj).getClass();
                return woiVar;
            case 22:
                zyb zybVar = (zyb) obj;
                zybVar.getClass();
                return zybVar.a;
            case 23:
                ((l8e) obj).getClass();
                return woiVar;
            case 24:
                fta ftaVar = (fta) obj;
                ftaVar.getClass();
                return fta.a(ftaVar, false, false, false, false, false, false, false, false, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, null, null, null, null, 0, 0, 0, false, null, null, null, null, null, false, false, false, null, false, null, null, null, null, false, false, false, null, null, -5, 262143);
            case 25:
                fta ftaVar2 = (fta) obj;
                ftaVar2.getClass();
                return fta.a(ftaVar2, false, false, false, false, false, false, false, false, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, null, null, null, null, 0, 0, 0, false, null, null, null, null, null, false, false, false, null, false, null, null, null, null, false, false, false, null, null, -65537, 262143);
            case 26:
                fta ftaVar3 = (fta) obj;
                ftaVar3.getClass();
                return fta.a(ftaVar3, false, false, false, false, false, false, false, false, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, null, null, null, null, 0, 0, 0, false, null, null, null, null, null, false, false, false, null, false, null, null, null, null, false, false, false, null, null, -129, 262143);
            case 27:
                fta ftaVar4 = (fta) obj;
                ftaVar4.getClass();
                return fta.a(ftaVar4, false, false, false, false, false, false, false, false, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, null, null, null, null, 0, 0, 0, false, null, null, null, null, null, false, false, false, null, false, null, null, null, null, false, false, false, null, null, -9, 262143);
            case 28:
                fta ftaVar5 = (fta) obj;
                ftaVar5.getClass();
                return fta.a(ftaVar5, false, false, false, false, false, false, false, false, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, null, null, null, null, 0, 0, 0, false, null, null, null, null, null, false, false, false, null, false, null, null, null, null, false, false, false, null, null, -17, 262143);
            default:
                fta ftaVar6 = (fta) obj;
                ftaVar6.getClass();
                return fta.a(ftaVar6, false, false, false, false, false, false, false, false, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, null, null, null, null, 0, 0, 0, false, null, null, null, null, null, false, false, false, null, false, null, null, null, null, false, false, false, null, null, -257, 262143);
        }
    }
}
