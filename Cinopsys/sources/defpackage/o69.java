package defpackage;

import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o69 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ o69(awa awaVar, zva zvaVar) {
        this.q = (byte) 12;
        this.t = zvaVar;
    }

    /* JADX WARN: Code duplicated, block: B:89:0x0274  */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        String strR;
        byte b = this.q;
        boolean z = false;
        int i = 0;
        z = false;
        woi woiVar = woi.a;
        Object obj2 = this.t;
        switch (b) {
            case 0:
                kad kadVar = (kad) obj;
                kadVar.getClass();
                kadVar.h = edg.v0(kadVar.a.c(qu8.Companion.serializer(), (qu8) obj2));
                return woiVar;
            case 1:
                kad kadVar2 = (kad) obj;
                kadVar2.getClass();
                kadVar2.h = edg.v0(kadVar2.a.c(py8.Companion.serializer(), (py8) obj2));
                return woiVar;
            case 2:
                kad kadVar3 = (kad) obj;
                kadVar3.getClass();
                kadVar3.h = edg.v0(kadVar3.a.c(ym8.Companion.serializer(), (ym8) obj2));
                return woiVar;
            case 3:
                if (((gj9) obj) != ((gj9) obj2)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 4:
                cq9 cq9Var = (cq9) obj2;
                cq9Var.show();
                return new mu(cq9Var, (byte) 9);
            case 5:
                kad kadVar4 = (kad) obj;
                kadVar4.getClass();
                kadVar4.h = edg.v0(kadVar4.a.c(fr9.Companion.serializer(), (fr9) obj2));
                return woiVar;
            case 6:
                if (((m8a) obj).a() == ((ut9) obj2)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 7:
                return obj != ((p3a) obj2) ? String.valueOf(obj) : "(this)";
            case 8:
                ujc ujcVar = (ujc) obj;
                ujcVar.getClass();
                ((pn6) obj2).j(ujcVar);
                return woiVar;
            case 9:
                ArrayList arrayList = ((vra) obj2).c;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ura uraVar = (ura) obj3;
                    uraVar.a.i(obj, uraVar.b);
                }
                return woiVar;
            case 10:
                return obj != ((q3a) obj2) ? String.valueOf(obj) : "(this)";
            case 11:
                return awa.n(true, (Double) obj2, (ym9) obj);
            case 12:
                zva zvaVar = (zva) obj2;
                ym9 ym9Var = (ym9) obj;
                ym9Var.getClass();
                return ym9.b(ym9Var, null, false, null, null, null, null, null, null, awa.j(zvaVar.a), zvaVar.b, null, false, null, 8191999);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                float fFloatValue = ((Float) obj).floatValue();
                u2b u2bVar = ((y2b) obj2).b;
                u2bVar.r.i(u2bVar.j(((c4b) u2bVar.e.u).h() + ul8.R(u2bVar.o() != 0 ? fFloatValue / u2bVar.o() : 0.0f)));
                return woiVar;
            case 14:
                String str = (String) obj;
                str.getClass();
                ((igb) obj2).h(new afb(str));
                return woiVar;
            case 15:
                phb phbVar = (phb) obj;
                phbVar.getClass();
                return Boolean.valueOf(!((HashSet) obj2).contains(ohb.d(phbVar)));
            case 16:
                ku1 ku1Var = (ku1) obj;
                ku1Var.getClass();
                ew ewVarA = hw.a();
                v76.o(ewVarA, ((fje) obj2).a(ku1Var.q.i(), ku1Var.q.getLayoutDirection(), ku1Var));
                return ku1Var.c(new o69((Object) ewVarA, (byte) 17));
            case 17:
                ew ewVar = (ew) obj2;
                ei7 ei7Var = (ei7) obj;
                ei7Var.getClass();
                ei7Var.a();
                ai2 ai2Var = ei7Var.q.t;
                long jO = ai2Var.O();
                ai2Var.H().j();
                try {
                    ((p26) ai2Var.t).g(ewVar, 0);
                    ph4.H0(ei7Var, rib.a, -4171388782784004096L, 5088012048950640640L, 0.0f, null, 0, 120);
                    return woiVar;
                } finally {
                    lra.v(ai2Var, jO);
                }
            case 18:
                ((l8a) obj2).m(((Integer) obj).intValue(), mp4.q);
                return woiVar;
            case 19:
                i9e i9eVar = (i9e) obj2;
                int iIntValue = ((Integer) obj).intValue();
                return i9eVar.g(iIntValue) + ": " + i9eVar.j(iIntValue).a();
            case 20:
                ((ez) ((qmb) obj2).b()).j((MotionEvent) obj);
                return woiVar;
            case 21:
                ujc ujcVar2 = (ujc) obj;
                ujcVar2.getClass();
                ((qf) obj2).j(ujcVar2);
                return woiVar;
            case 22:
                pl3 pl3Var = (pl3) obj;
                pl3Var.getClass();
                ((ftg) obj2).j(pl3Var);
                return woiVar;
            case 23:
                b4b b4bVar = (b4b) obj2;
                u4h u4hVar = (u4h) obj;
                u4hVar.getClass();
                boolean zF = u4hVar.f();
                boolean zD = u4hVar.d();
                float fH = b4bVar.h();
                float f = sj6.a;
                if (zF && !zD && fH > 0.7f) {
                    b4bVar.i(b4bVar.h() - 0.05f);
                }
                return woiVar;
            case 24:
                ((sv2) obj2).g0(Boolean.FALSE);
                return woiVar;
            case 25:
                v30 v30Var = (v30) obj2;
                p1f p1fVar = (p1f) obj;
                p1fVar.getClass();
                String str2 = p1fVar.n;
                if (str2 == null) {
                    str2 = p1fVar.c;
                }
                return (v30Var == null || (strR = q6e.R(v30Var, str2, p1fVar.A)) == null) ? str2 : strR;
            case 26:
                ((Boolean) obj).getClass();
                ((vm1) obj2).b();
                return woiVar;
            case 27:
                ujc ujcVar3 = (ujc) obj;
                ujcVar3.getClass();
                ((pc3) obj2).j(jn4.h0(ujcVar3));
                return woiVar;
            case 28:
                pc3 pc3Var = (pc3) obj2;
                List<oag> list = (List) obj;
                list.getClass();
                ArrayList arrayList2 = new ArrayList(rl2.t0(list, 10));
                for (oag oagVar : list) {
                    oagVar.getClass();
                    arrayList2.add(new px(oagVar));
                }
                pc3Var.j(arrayList2);
                return woiVar;
            default:
                ujc ujcVar4 = (ujc) obj;
                ujcVar4.getClass();
                ((pc3) obj2).j(jn4.h0(ujcVar4));
                return woiVar;
        }
    }

    public /* synthetic */ o69(y2b y2bVar, hqd hqdVar) {
        this.q = (byte) 13;
        this.t = y2bVar;
    }

    public /* synthetic */ o69(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }
}
