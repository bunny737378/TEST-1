package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class ny0 extends ojg implements vt5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ny0(Object obj, ja3 ja3Var, byte b) {
        super(3, ja3Var);
        this.w = b;
        this.y = obj;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        Object obj4 = this.y;
        switch (b) {
            case 0:
                ny0 ny0Var = new ny0((uy0) obj4, (ja3) obj3, (byte) 0);
                ny0Var.z = (nkf) obj;
                ny0Var.x = (a3d) obj2;
                return ny0Var.x(woiVar);
            case 1:
                ny0 ny0Var2 = new ny0((uy0) obj4, (ja3) obj3, (byte) 1);
                ny0Var2.z = (mxj) obj;
                ny0Var2.x = (a3d) obj2;
                return ny0Var2.x(woiVar);
            case 2:
                ny0 ny0Var3 = new ny0((l0a) obj4, (ja3) obj3, (byte) 2);
                ny0Var3.z = (nz9) obj;
                ny0Var3.x = (v30) obj2;
                return ny0Var3.x(woiVar);
            case 3:
                ny0 ny0Var4 = new ny0((l8a) obj4, (ja3) obj3, (byte) 3);
                ny0Var4.z = (List) obj;
                ny0Var4.x = (c8a) obj2;
                return ny0Var4.x(woiVar);
            case 4:
                ny0 ny0Var5 = new ny0((f7i) obj4, (ja3) obj3, (byte) 4);
                ny0Var5.z = (qsc) obj;
                ny0Var5.x = (n0a) obj2;
                return ny0Var5.x(woiVar);
            case 5:
                ny0 ny0Var6 = new ny0((f7i) obj4, (ja3) obj3, (byte) 5);
                ny0Var6.z = (p7j) obj;
                ny0Var6.x = (n0a) obj2;
                return ny0Var6.x(woiVar);
            case 6:
                ny0 ny0Var7 = new ny0((f7i) obj4, (ja3) obj3, (byte) 6);
                ny0Var7.z = (wsc) obj;
                ny0Var7.x = (cze) obj2;
                return ny0Var7.x(woiVar);
            default:
                ny0 ny0Var8 = new ny0((f7i) obj4, (ja3) obj3, (byte) 7);
                ny0Var8.z = (b8j) obj;
                ny0Var8.x = (cze) obj2;
                return ny0Var8.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        Object obj2 = this.y;
        switch (b) {
            case 0:
                uy0 uy0Var = (uy0) obj2;
                nkf nkfVar = (nkf) this.z;
                a3d a3dVar = (a3d) this.x;
                d26.N(obj);
                if (nkfVar == null) {
                    if (a3dVar == null) {
                        return null;
                    }
                    uy0Var.getClass();
                    return uy0.a(a3dVar.b(), a3dVar.a(), a3dVar.c(), false);
                }
                int i = nkfVar.a;
                int i2 = nkfVar.b;
                gu3 gu3Var = gu3.a;
                long jA = gu3.A();
                of5 of5Var = vah.b;
                vah vahVarS = bf3.S("America/New_York");
                o37 o37Var = o37.u;
                ea8 ea8VarA = rn3.b0(rn3.z(jA), vahVarS).a();
                eu3.Companion.getClass();
                long j = rn3.t(tl8.I(ea8VarA, 1, eu3.a), vahVarS).q;
                uy0Var.getClass();
                return uy0.a(i, i2, j, true);
            case 1:
                uy0 uy0Var2 = (uy0) obj2;
                mxj mxjVar = (mxj) this.z;
                a3d a3dVar2 = (a3d) this.x;
                d26.N(obj);
                if (mxjVar == null) {
                    if (a3dVar2 == null) {
                        return null;
                    }
                    uy0Var2.getClass();
                    return uy0.a(a3dVar2.b(), a3dVar2.a(), a3dVar2.c(), false);
                }
                int i3 = mxjVar.a;
                int i4 = mxjVar.b;
                long j2 = mxjVar.c;
                uy0Var2.getClass();
                return uy0.a(i3, i4, j2, true);
            case 2:
                nz9 nz9Var = (nz9) this.z;
                v30 v30Var = (v30) this.x;
                d26.N(obj);
                nv9 nv9Var = nz9Var.d;
                if (nv9Var == null || !nz9Var.e) {
                    return nz9Var;
                }
                l0a l0aVar = (l0a) obj2;
                gw0 gw0Var = l0aVar.d;
                wv0 wv0Var = l0aVar.b;
                Set set = gw0.b;
                return gw0Var.b(wv0Var, ty1.u0, null) ? nz9.a(nz9Var, false, false, null, nv9.a(nv9Var, null, q6e.R(v30Var, nv9Var.b, nv9Var.t), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 268435453), null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -9, -1, 4194303) : nz9Var;
            case 3:
                List list = (List) this.z;
                c8a c8aVar = (c8a) this.x;
                d26.N(obj);
                return new b8a(((l8a) obj2).g, true, ayc.h0(r7a.c(list, c8aVar.a)), c8aVar.c, c8aVar.b, c8aVar.d, c8aVar.e, c8aVar.f, c8aVar.g, c8aVar.h);
            case 4:
                qsc qscVar = (qsc) this.z;
                n0a n0aVar = (n0a) this.x;
                d26.N(obj);
                if (n0aVar == null) {
                    String strValueOf = String.valueOf(qscVar.d.c.a);
                    l1i l1iVar = qscVar.d;
                    yyh yyhVar = l1iVar.c;
                    return new n0a(strValueOf, yyhVar.d, yyhVar.c, yyhVar.b, l1iVar.a, l1iVar.b, (d3j) null, Integer.valueOf(qscVar.b), (Double) null, (String) null, (String) null, qscVar.a, 0L, l1iVar.f, l1iVar.k, l1iVar.w, (Long) null, 0, false, true, 929409);
                }
                String str = n0aVar.m;
                boolean zE = f7i.e(qscVar.a, str);
                k3b k3bVar = zE ? new k3b(Integer.valueOf(qscVar.b), qscVar.a) : new k3b(n0aVar.i, str);
                Integer num = (Integer) k3bVar.q;
                String str2 = (String) k3bVar.t;
                l1i l1iVar2 = qscVar.d;
                yyh yyhVar2 = l1iVar2.c;
                Integer num2 = yyhVar2.d;
                if (num2 == null) {
                    num2 = n0aVar.c;
                }
                Integer num3 = num2;
                String str3 = yyhVar2.c;
                if (str3 == null) {
                    str3 = n0aVar.d;
                }
                String str4 = str3;
                boolean z = zE || n0aVar.u;
                Integer num4 = l1iVar2.f;
                if (num4 == null) {
                    num4 = n0aVar.o;
                }
                Integer num5 = num4;
                Double d = l1iVar2.k;
                if (d == null) {
                    d = n0aVar.p;
                }
                Double d2 = d;
                String str5 = l1iVar2.w;
                if (str5 == null) {
                    str5 = n0aVar.q;
                }
                String str6 = str5;
                gu3 gu3Var2 = gu3.a;
                return n0a.a(n0aVar, num3, str4, null, num, null, null, null, str2, gu3.A(), num5, d2, str6, 0, false, z, 921331);
            case 5:
                p7j p7jVar = (p7j) this.z;
                n0a n0aVar2 = (n0a) this.x;
                d26.N(obj);
                d3j d3jVar = d3j.t;
                if (n0aVar2 == null) {
                    String strValueOf2 = String.valueOf(p7jVar.f.c.a);
                    l1i l1iVar3 = p7jVar.f;
                    yyh yyhVar3 = l1iVar3.c;
                    return new n0a(strValueOf2, yyhVar3.d, yyhVar3.c, yyhVar3.b, l1iVar3.a, l1iVar3.b, d3jVar, (Integer) null, (Double) null, (String) null, p7jVar.c, (String) null, 0L, l1iVar3.f, l1iVar3.k, l1iVar3.w, (Long) null, 0, true, false, 1455873);
                }
                String str7 = n0aVar2.l;
                if (f7i.e(p7jVar.c, str7)) {
                    str7 = p7jVar.c;
                }
                String str8 = str7;
                l1i l1iVar4 = p7jVar.f;
                yyh yyhVar4 = l1iVar4.c;
                Integer num6 = yyhVar4.d;
                if (num6 == null) {
                    num6 = n0aVar2.c;
                }
                String str9 = yyhVar4.c;
                if (str9 == null) {
                    str9 = n0aVar2.d;
                }
                String str10 = str9;
                d3j d3jVar2 = n0aVar2.h;
                d3j d3jVar3 = d3j.u;
                if (d3jVar2 != d3jVar3) {
                    d3jVar3 = d3jVar;
                }
                Integer num7 = l1iVar4.f;
                if (num7 == null) {
                    num7 = n0aVar2.o;
                }
                Integer num8 = num7;
                Double d3 = l1iVar4.k;
                if (d3 == null) {
                    d3 = n0aVar2.p;
                }
                Double d4 = d3;
                String str11 = l1iVar4.w;
                if (str11 == null) {
                    str11 = n0aVar2.q;
                }
                String str12 = str11;
                gu3 gu3Var3 = gu3.a;
                return n0a.a(n0aVar2, num6, str10, d3jVar3, null, null, null, str8, null, gu3.A(), num8, d4, str12, 0, true, false, 1447795);
            case 6:
                wsc wscVar = (wsc) this.z;
                cze czeVar = (cze) this.x;
                d26.N(obj);
                if (czeVar == null) {
                    String strValueOf3 = String.valueOf(wscVar.d.c.a);
                    hai haiVar = wscVar.d;
                    yyh yyhVar5 = haiVar.c;
                    return new cze(strValueOf3, yyhVar5.d, yyhVar5.c, yyhVar5.e, yyhVar5.b, haiVar.a, haiVar.b, null, false, false, Integer.valueOf(wscVar.b), null, null, null, 0, null, null, wscVar.a, null, 0L, null, haiVar.f, haiVar.k, 0, null, null, null, true, -205554047, 1);
                }
                String str13 = czeVar.g;
                String str14 = czeVar.w;
                String str15 = wscVar.a;
                hai haiVar2 = wscVar.d;
                boolean zE2 = f7i.e(str15, str14);
                k3b k3bVar2 = zE2 ? new k3b(Integer.valueOf(wscVar.b), wscVar.a) : new k3b(czeVar.p, str14);
                Integer num9 = (Integer) k3bVar2.q;
                String str16 = (String) k3bVar2.t;
                yyh yyhVar6 = haiVar2.c;
                Integer num10 = yyhVar6.d;
                if (num10 == null) {
                    num10 = czeVar.c;
                }
                String str17 = yyhVar6.c;
                if (str17 == null) {
                    str17 = czeVar.d;
                }
                Integer num11 = yyhVar6.e;
                if (num11 == null) {
                    num11 = czeVar.e;
                }
                Integer num12 = num11;
                if (str13.length() == 0) {
                    str13 = haiVar2.a;
                }
                String str18 = str13;
                Integer num13 = haiVar2.b;
                if (num13 == null) {
                    num13 = czeVar.i;
                }
                Integer num14 = num13;
                String str19 = haiVar2.w;
                if (str19 == null) {
                    str19 = czeVar.j;
                }
                String str20 = str19;
                boolean z2 = zE2 || czeVar.H;
                Integer num15 = haiVar2.f;
                if (num15 == null) {
                    num15 = czeVar.A;
                }
                Integer num16 = num15;
                Double d5 = haiVar2.k;
                if (d5 == null) {
                    d5 = czeVar.B;
                }
                Double d6 = d5;
                gu3 gu3Var4 = gu3.a;
                return cze.a(czeVar, num10, str17, num12, str18, num14, str20, false, num9, null, null, null, null, str16, gu3.A(), num16, d6, z2, -222331741, 1);
            default:
                b8j b8jVar = (b8j) this.z;
                cze czeVar2 = (cze) this.x;
                d26.N(obj);
                if (czeVar2 == null) {
                    String strValueOf4 = String.valueOf(b8jVar.f.c.a);
                    hai haiVar3 = b8jVar.f;
                    yyh yyhVar7 = haiVar3.c;
                    return new cze(strValueOf4, yyhVar7.d, yyhVar7.c, yyhVar7.e, yyhVar7.b, haiVar3.a, haiVar3.b, haiVar3.w, true, false, null, null, haiVar3.x, null, 0, null, b8jVar.c, null, null, 0L, null, haiVar3.f, haiVar3.k, 0, null, null, null, false, -203563903, 3);
                }
                String str21 = czeVar2.g;
                String str22 = czeVar2.v;
                String str23 = b8jVar.c;
                hai haiVar4 = b8jVar.f;
                if (f7i.e(str23, str22)) {
                    str22 = b8jVar.c;
                }
                String str24 = str22;
                yyh yyhVar8 = haiVar4.c;
                Integer num17 = yyhVar8.d;
                if (num17 == null) {
                    num17 = czeVar2.c;
                }
                String str25 = yyhVar8.c;
                if (str25 == null) {
                    str25 = czeVar2.d;
                }
                Integer num18 = yyhVar8.e;
                if (num18 == null) {
                    num18 = czeVar2.e;
                }
                if (str21.length() == 0) {
                    str21 = haiVar4.a;
                }
                String str26 = str21;
                Integer num19 = haiVar4.b;
                if (num19 == null) {
                    num19 = czeVar2.i;
                }
                Integer num20 = num19;
                String str27 = haiVar4.w;
                if (str27 == null) {
                    str27 = czeVar2.j;
                }
                String str28 = str27;
                Integer num21 = haiVar4.x;
                if (num21 == null) {
                    num21 = czeVar2.r;
                }
                Integer num22 = num21;
                Integer num23 = haiVar4.f;
                if (num23 == null) {
                    num23 = czeVar2.A;
                }
                Integer num24 = num23;
                Double d7 = haiVar4.k;
                if (d7 == null) {
                    d7 = czeVar2.B;
                }
                Double d8 = d7;
                gu3 gu3Var5 = gu3.a;
                return cze.a(czeVar2, num17, str25, num18, str26, num20, str28, true, null, null, num22, null, str24, null, gu3.A(), num24, d8, false, -220341085, 3);
        }
    }
}
