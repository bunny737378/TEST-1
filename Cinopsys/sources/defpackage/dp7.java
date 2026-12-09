package defpackage;

import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dp7 implements ut5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ dp7(byte b) {
        this.q = b;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        String str = null;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                bi4 bi4Var = ((fp7) obj2).c;
                return bn1.O((int[]) bi4Var.c, (int[]) bi4Var.e);
            case 1:
                ((wn4) obj).a = (vx5) obj2;
                return woiVar;
            case 2:
                ((wn4) obj).b = ((Float) obj2).floatValue();
                return woiVar;
            case 3:
                ((wn4) obj).c = (ym2) obj2;
                return woiVar;
            case 4:
                ((wn4) obj).d = (ym2) obj2;
                return woiVar;
            case 5:
                ((Integer) obj).intValue();
                pz7 pz7Var = (pz7) obj2;
                pz7Var.getClass();
                return pz7Var.b + "_" + pz7Var.a;
            case 6:
                ((Integer) obj2).getClass();
                a18.e(nal.K(1), (uu5) obj);
                return woiVar;
            case 7:
                ((Integer) obj).getClass();
                ((Integer) obj2).getClass();
                return woiVar;
            case 8:
                vjh vjhVar = (vjh) obj;
                vjh vjhVar2 = (vjh) obj2;
                String str2 = vjhVar.c;
                if (xcg.X0(str2)) {
                    str2 = null;
                }
                if (str2 == null) {
                    str2 = vjhVar2.c;
                }
                String str3 = vjhVar.e;
                if (str3 != null && !xcg.X0(str3)) {
                    str = str3;
                }
                if (str == null) {
                    str = vjhVar2.e;
                }
                return vjh.b(vjhVar, str2, str);
            case 9:
                cnh cnhVar = (cnh) obj;
                cnh cnhVar2 = (cnh) obj2;
                String str4 = cnhVar.b;
                if (xcg.X0(str4)) {
                    str4 = null;
                }
                if (str4 == null) {
                    str4 = cnhVar2.b;
                }
                String str5 = str4;
                String str6 = cnhVar.e;
                if (str6 != null && !xcg.X0(str6)) {
                    str = str6;
                }
                if (str == null) {
                    str = cnhVar2.e;
                }
                String str7 = str;
                int i = cnhVar.a;
                String str8 = cnhVar.c;
                List list = cnhVar.d;
                List list2 = cnhVar.f;
                String str9 = cnhVar.g;
                String str10 = cnhVar.h;
                Double d = cnhVar.i;
                Integer num = cnhVar.j;
                List list3 = cnhVar.k;
                String str11 = cnhVar.l;
                String str12 = cnhVar.m;
                String str13 = cnhVar.n;
                String str14 = cnhVar.o;
                List list4 = cnhVar.p;
                Integer num2 = cnhVar.q;
                Integer num3 = cnhVar.r;
                kfh kfhVar = cnhVar.s;
                zfh zfhVar = cnhVar.t;
                keh kehVar = cnhVar.u;
                ijh ijhVar = cnhVar.v;
                boh bohVar = cnhVar.w;
                rjh rjhVar = cnhVar.x;
                List list5 = cnhVar.y;
                String str15 = cnhVar.z;
                List list6 = cnhVar.A;
                List list7 = cnhVar.B;
                List list8 = cnhVar.C;
                String str16 = cnhVar.D;
                String str17 = cnhVar.E;
                List list9 = cnhVar.F;
                List list10 = cnhVar.G;
                fnh fnhVar = cnhVar.H;
                fgh fghVar = cnhVar.I;
                fgh fghVar2 = cnhVar.J;
                str5.getClass();
                return new cnh(i, str5, str8, list, str7, list2, str9, str10, d, num, list3, str11, str12, str13, str14, list4, num2, num3, kfhVar, zfhVar, kehVar, ijhVar, bohVar, rjhVar, list5, str15, list6, list7, list8, str16, str17, list9, list10, fnhVar, fghVar, fghVar2);
            case 10:
                vjh vjhVar3 = (vjh) obj;
                vjh vjhVar4 = (vjh) obj2;
                String str18 = vjhVar3.c;
                if (xcg.X0(str18)) {
                    str18 = null;
                }
                if (str18 == null) {
                    str18 = vjhVar4.c;
                }
                String str19 = vjhVar3.e;
                if (str19 != null && !xcg.X0(str19)) {
                    str = str19;
                }
                if (str == null) {
                    str = vjhVar4.e;
                }
                return vjh.b(vjhVar3, str18, str);
            case 11:
                ((Integer) obj2).getClass();
                wj7.b(nal.K(1), (uu5) obj);
                return woiVar;
            case 12:
                ((Integer) obj2).getClass();
                xg7.i(nal.K(1), (uu5) obj);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((Integer) obj2).getClass();
                xg7.n(nal.K(1), (uu5) obj);
                return woiVar;
            case 14:
                ((Integer) obj2).getClass();
                xg7.l(nal.K(1), (uu5) obj);
                return woiVar;
            case 15:
                uu5 uu5Var = (uu5) obj;
                ((Integer) obj2).getClass();
                uu5Var.i0(-511854661);
                WeakHashMap weakHashMap = mak.w;
                du7 du7Var = new du7(e9e.j(uu5Var).l, 48);
                uu5Var.r(false);
                return du7Var;
            case 16:
                ((Integer) obj2).getClass();
                xg7.N(nal.K(1), (uu5) obj);
                return woiVar;
            case 17:
                int iIntValue = ((Integer) obj).intValue();
                if (((ux5) obj2) instanceof le) {
                    iIntValue++;
                }
                return Integer.valueOf(iIntValue);
            case 18:
                u25 u25Var = (u25) obj;
                ux5 ux5Var = (ux5) obj2;
                if ((ux5Var instanceof u8k) || (ux5Var instanceof nb6) || (ux5Var instanceof nb3)) {
                    return new u25(u25Var.a.d(ux5Var), u25Var.b);
                }
                return new u25(u25Var.a, u25Var.b.d(ux5Var));
            case 19:
                uu5 uu5Var2 = (uu5) obj;
                ((Integer) obj2).getClass();
                uu5Var2.i0(-538172484);
                WeakHashMap weakHashMap2 = mak.w;
                rz rzVar = e9e.j(uu5Var2).c;
                uu5Var2.r(false);
                return rzVar;
            case 20:
                return Integer.valueOf(((sa9) obj).u(((Integer) obj2).intValue()));
            case 21:
                return Integer.valueOf(((sa9) obj).D(((Integer) obj2).intValue()));
            case 22:
                return Integer.valueOf(((sa9) obj).e0(((Integer) obj2).intValue()));
            case 23:
                return Integer.valueOf(((sa9) obj).d(((Integer) obj2).intValue()));
            case 24:
                bw7 bw7Var = (bw7) obj2;
                bw7Var.getClass();
                return Boolean.valueOf(e77.i(obj, bw7Var.a));
            case 25:
                bw7 bw7Var2 = (bw7) obj2;
                bw7Var2.getClass();
                return Boolean.valueOf(e77.i(obj, bw7Var2.a));
            case 26:
                return Boolean.valueOf(e77.i(obj, obj2));
            case 27:
                return Boolean.valueOf(e77.i(obj, obj2));
            case 28:
                return Boolean.valueOf(e77.i(obj, obj2));
            default:
                return Boolean.valueOf(e77.i(obj, obj2));
        }
    }

    public /* synthetic */ dp7(int i, byte b) {
        this.q = b;
    }
}
