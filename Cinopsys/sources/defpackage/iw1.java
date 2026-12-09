package defpackage;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.widget.Toast;
import com.cinopsys.movieshows.MainActivity;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class iw1 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iw1(sc6 sc6Var, de6 de6Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 9;
        vh9 vh9Var = wh9.Companion;
        this.y = sc6Var;
        this.z = de6Var;
    }

    private final Object A(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT * FROM notes\n        WHERE backend_id = ?\n          AND media_type IN ('EPISODE', 'SEASON')\n        ");
        try {
            jjdVarF0.A(1, (String) this.y);
            int iP = dtk.p(jjdVarF0, "id");
            int iP2 = dtk.p(jjdVarF0, "backend_note_id");
            int iP3 = dtk.p(jjdVarF0, "media_type");
            int iP4 = dtk.p(jjdVarF0, "backend_id");
            int iP5 = dtk.p(jjdVarF0, "season_number");
            int iP6 = dtk.p(jjdVarF0, "episode_number");
            int iP7 = dtk.p(jjdVarF0, "note_text");
            int iP8 = dtk.p(jjdVarF0, "created_at");
            int iP9 = dtk.p(jjdVarF0, "updated_at");
            int iP10 = dtk.p(jjdVarF0, "local_updated_at");
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                arrayList.add(new cea(jjdVarF0.getLong(iP), jjdVarF0.isNull(iP2) ? null : jjdVarF0.L(iP2), hi2.o(jjdVarF0.L(iP3)), jjdVarF0.L(iP4), (int) jjdVarF0.getLong(iP5), (int) jjdVarF0.getLong(iP6), jjdVarF0.L(iP7), jjdVarF0.isNull(iP8) ? null : jjdVarF0.L(iP8), jjdVarF0.isNull(iP9) ? null : jjdVarF0.L(iP9), jjdVarF0.getLong(iP10)));
            }
            return arrayList;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object B(Object obj) {
        d26.N(obj);
        e4a e4aVar = (e4a) this.z;
        float f = h9c.a;
        if (((ix4) e4aVar.getValue()).l) {
            Toast.makeText((Context) this.x, R.string.rewatch_same_minute, 0).show();
            ((yec) this.y).x.e();
        }
        return woi.a;
    }

    private final Object C(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0((String) this.y);
        try {
            Iterator it = ((Set) this.z).iterator();
            int i = 1;
            while (it.hasNext()) {
                jjdVarF0.e(i, ((Number) it.next()).intValue());
                i++;
            }
            int iP = dtk.p(jjdVarF0, "id");
            int iP2 = dtk.p(jjdVarF0, "country_code");
            int iP3 = dtk.p(jjdVarF0, "media_type");
            int iP4 = dtk.p(jjdVarF0, "provider_id");
            int iP5 = dtk.p(jjdVarF0, "provider_name");
            int iP6 = dtk.p(jjdVarF0, "logo_path");
            int iP7 = dtk.p(jjdVarF0, "display_priority");
            int iP8 = dtk.p(jjdVarF0, "updated_at");
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                int i2 = iP2;
                int i3 = iP3;
                arrayList.add(new ngc(jjdVarF0.getLong(iP), jjdVarF0.L(iP2), jjdVarF0.L(iP3), (int) jjdVarF0.getLong(iP4), jjdVarF0.L(iP5), jjdVarF0.isNull(iP6) ? null : jjdVarF0.L(iP6), (int) jjdVarF0.getLong(iP7), jjdVarF0.getLong(iP8)));
                iP2 = i2;
                iP3 = i3;
            }
            return arrayList;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object E(Object obj) {
        Object acdVar;
        woi woiVar = woi.a;
        d26.N(obj);
        try {
            ((zxc) this.y).b.close();
            acdVar = woiVar;
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        CancellationException cancellationException = (CancellationException) this.z;
        Throwable thA = dcd.a(acdVar);
        if (thA != null) {
            gq4.G(cancellationException, thA);
        }
        return woiVar;
    }

    private final Object F(Object obj) {
        d26.N(obj);
        e4a e4aVar = (e4a) this.z;
        if (((jtd) e4aVar.getValue()).s != null && !((List) this.y).contains(((jtd) e4aVar.getValue()).j)) {
            ((xtd) this.x).f(new xrd(itd.u));
        }
        return woi.a;
    }

    private final Object G(Object obj) {
        d26.N(obj);
        dwg dwgVar = (dwg) this.x;
        itd itdVar = null;
        th9 th9Var = dwgVar != null ? dwgVar.a : null;
        int i = th9Var == null ? -1 : gtd.a[th9Var.ordinal()];
        if (i != -1) {
            if (i == 1) {
                itdVar = itd.v;
            } else if (i == 2) {
                itdVar = itd.w;
            } else if (i == 3) {
                itdVar = itd.x;
            } else {
                if (i != 4) {
                    qp3.c();
                    return null;
                }
                itdVar = itd.z;
            }
        }
        woi woiVar = woi.a;
        if (itdVar != null && ((List) this.y).contains(itdVar)) {
            ((xtd) this.z).f(new xrd(itdVar));
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:169:0x0315  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final Object z(Object obj) {
        int i;
        hoe li0Var;
        String str;
        hoe bi0Var;
        di0 di0Var;
        usb usbVar = (usb) this.x;
        d26.N(obj);
        jv2 jv2Var = (jv2) this.y;
        String str2 = (String) this.z;
        jv2Var.getClass();
        str2.getClass();
        iqh iqhVar = jv2Var.a;
        de4 de4Var = new de4((ArrayList) iqhVar.a, (vm4) iqhVar.f, (ArrayList) iqhVar.b, (ArrayList) iqhVar.c, (ArrayList) iqhVar.d, (HashSet) iqhVar.e);
        byte b = 0;
        int i2 = 0;
        while (true) {
            int length = str2.length();
            int i3 = i2;
            while (true) {
                i = -1;
                if (i3 >= length) {
                    i3 = -1;
                    break;
                }
                char cCharAt = str2.charAt(i3);
                if (cCharAt == '\n' || cCharAt == '\r') {
                    break;
                }
                i3++;
            }
            if (i3 == -1) {
                break;
            }
            de4Var.h(i2, str2.substring(i2, i3));
            i2 = i3 + 1;
            if (i2 < str2.length() && str2.charAt(i3) == '\r' && str2.charAt(i2) == '\n') {
                i2 = i3 + 2;
            }
        }
        if (!str2.isEmpty() && (i2 == 0 || i2 < str2.length())) {
            de4Var.h(i2, str2.substring(i2));
        }
        de4Var.e(de4Var.s.size());
        qv4 qv4Var = new qv4(de4Var.l, de4Var.m, de4Var.n, de4Var.o, de4Var.r);
        de4Var.k.getClass();
        v17 v17Var = new v17(qv4Var);
        ArrayList arrayList = de4Var.t;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj2 = arrayList.get(i4);
            i4++;
            ((u) obj2).i(v17Var);
        }
        ae4 ae4Var = (ae4) de4Var.q.b;
        ArrayList arrayList2 = (ArrayList) iqhVar.g;
        int size2 = arrayList2.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj3 = arrayList2.get(i5);
            i5++;
            zr0 zr0Var = (zr0) obj3;
            zr0Var.getClass();
            dm dmVar = new dm();
            dmVar.b = zr0Var;
            dmVar.a = 0;
            dmVar.n(ae4Var);
        }
        o1d o1dVar = new o1d();
        je0 je0Var = new je0();
        xba xbaVar = null;
        je0Var.addLast(new na3(ae4Var, null, new os(o1dVar, (byte) 1)));
        while (!je0Var.isEmpty()) {
            na3 na3Var = (na3) je0Var.removeLast();
            xba xbaVar2 = na3Var.a;
            di0 di0Var2 = na3Var.b;
            xba xbaVar3 = xbaVar;
            xba xbaVar4 = xbaVar3;
            Object obj4 = xbaVar4;
            di0 di0Var3 = xbaVar4;
            while (xbaVar2 != null) {
                if (xbaVar2 instanceof ej1) {
                    li0Var = nh0.F;
                } else if (xbaVar2 instanceof hq1) {
                    hq1 hq1Var = (hq1) xbaVar2;
                    String str3 = hq1Var.g;
                    li0Var = new vi0((str3 == null || str3.isEmpty()) ? (char) 0 : hq1Var.g.charAt(0));
                } else if (xbaVar2 instanceof xi2) {
                    String str4 = ((xi2) xbaVar2).g;
                    str4.getClass();
                    li0Var = new oh0(str4);
                } else if (xbaVar2 instanceof ae4) {
                    li0Var = qh0.F;
                } else if (xbaVar2 instanceof bp4) {
                    String str5 = ((bp4) xbaVar2).g;
                    str5.getClass();
                    li0Var = new rh0(str5);
                } else {
                    if (xbaVar2 instanceof p85) {
                        p85 p85Var = (p85) xbaVar2;
                        String str6 = p85Var.l;
                        str6.getClass();
                        String str7 = p85Var.g;
                        char cCharAt2 = (str7 == null || str7.isEmpty()) ? (char) 0 : p85Var.g.charAt(0);
                        int i6 = p85Var.j;
                        Integer num = p85Var.h;
                        int iIntValue = num != null ? num.intValue() : 0;
                        String str8 = p85Var.k;
                        str8.getClass();
                        bi0Var = new sh0(cCharAt2, iIntValue, i6, str8, str6);
                    } else if (xbaVar2 instanceof n76) {
                        li0Var = th0.F;
                    } else if (xbaVar2 instanceof wa6) {
                        li0Var = new uh0(((wa6) xbaVar2).g);
                    } else if (xbaVar2 instanceof k6h) {
                        li0Var = ui0.F;
                    } else if (xbaVar2 instanceof xl6) {
                        String str9 = ((xl6) xbaVar2).g;
                        str9.getClass();
                        li0Var = new wh0(str9);
                    } else if (xbaVar2 instanceof ul6) {
                        String str10 = ((ul6) xbaVar2).g;
                        str10.getClass();
                        li0Var = new vh0(str10);
                    } else {
                        if (xbaVar2 instanceof pt6) {
                            pt6 pt6Var = (pt6) xbaVar2;
                            String str11 = pt6Var.g;
                            if (str11 != null) {
                                String str12 = pt6Var.h;
                                bi0Var = new xh0(str12 != null ? str12 : "", str11);
                            } else {
                                li0Var = null;
                            }
                        } else if (xbaVar2 instanceof jz6) {
                            String str13 = ((jz6) xbaVar2).g;
                            str13.getClass();
                            li0Var = new yh0(str13);
                        } else if (xbaVar2 instanceof mv7) {
                            mv7 mv7Var = (mv7) xbaVar2;
                            String str14 = mv7Var.h;
                            str = str14 != null ? str14 : "";
                            String str15 = mv7Var.g;
                            str15.getClass();
                            li0Var = new ai0(str15, str);
                        } else if (xbaVar2 instanceof t38) {
                            li0Var = ci0.F;
                        } else if (xbaVar2 instanceof asa) {
                            asa asaVar = (asa) xbaVar2;
                            Integer num2 = asaVar.h;
                            int iIntValue2 = num2 != null ? num2.intValue() : 0;
                            String str16 = asaVar.g;
                            li0Var = new ii0((str16 == null || str16.isEmpty()) ? (char) 0 : asaVar.g.charAt(0), iIntValue2);
                        } else if (xbaVar2 instanceof n3b) {
                            li0Var = ji0.F;
                        } else if (xbaVar2 instanceof d1g) {
                            li0Var = ki0.F;
                        } else if (xbaVar2 instanceof hdg) {
                            String str17 = ((hdg) xbaVar2).g;
                            str17.getClass();
                            li0Var = new mi0(str17);
                        } else if (xbaVar2 instanceof wyg) {
                            String str18 = ((wyg) xbaVar2).g;
                            str18.getClass();
                            li0Var = new ti0(str18);
                        } else if (xbaVar2 instanceof uv7) {
                            uv7 uv7Var = (uv7) xbaVar2;
                            String str19 = uv7Var.i;
                            str = str19 != null ? str19 : "";
                            String str20 = uv7Var.h;
                            str20.getClass();
                            String str21 = uv7Var.g;
                            str21.getClass();
                            bi0Var = new bi0(str21, str20, str);
                        } else if (xbaVar2 instanceof ewg) {
                            li0Var = ri0.F;
                        } else if (xbaVar2 instanceof kwg) {
                            li0Var = qi0.F;
                        } else if (xbaVar2 instanceof hwg) {
                            li0Var = ni0.F;
                        } else if (xbaVar2 instanceof xwg) {
                            li0Var = si0.F;
                        } else if (xbaVar2 instanceof jwg) {
                            jwg jwgVar = (jwg) xbaVar2;
                            boolean z = jwgVar.g;
                            int i7 = jwgVar.h;
                            int i8 = i7 == 0 ? i : fi0.a[lra.E(i7)];
                            pi0 pi0Var = pi0.q;
                            if (i8 != i && i8 != 1) {
                                if (i8 == 2) {
                                    pi0Var = pi0.t;
                                } else if (i8 == 3) {
                                    pi0Var = pi0.u;
                                }
                            }
                            li0Var = new oi0(z, pi0Var);
                        } else if (xbaVar2 instanceof gcg) {
                            String str22 = ((gcg) xbaVar2).g;
                            str22.getClass();
                            li0Var = new li0(str22);
                        } else {
                            li0Var = null;
                        }
                    }
                    li0Var = bi0Var;
                }
                if (li0Var != null) {
                    di0 di0Var4 = di0Var3 == 0 ? null : di0Var3;
                    gi0 gi0Var = new gi0();
                    gi0Var.a = di0Var2;
                    gi0Var.b = null;
                    gi0Var.c = null;
                    gi0Var.d = di0Var4;
                    gi0Var.e = null;
                    di0Var = new di0(li0Var, gi0Var);
                } else {
                    di0Var = null;
                }
                if (di0Var != null) {
                    if (obj4 == null) {
                        obj4 = di0Var;
                    }
                    if (di0Var3 != 0) {
                        di0Var3.b.e = di0Var;
                    }
                    xba xbaVar5 = xbaVar2.b;
                    if (xbaVar5 != null) {
                        je0Var.addLast(new na3(xbaVar5, di0Var, new ei0(di0Var, b)));
                    }
                    xbaVar2 = xbaVar2.e;
                    di0Var3 = di0Var;
                } else {
                    xbaVar3 = xbaVar2;
                    xbaVar2 = null;
                }
                i = -1;
                di0Var3 = di0Var3;
                obj4 = obj4;
            }
            if (xbaVar3 != null) {
                if (xbaVar3.e == null && di0Var2 != null) {
                    di0Var2.b.c = null;
                }
            } else if (di0Var2 != null) {
                di0Var2.b.c = di0Var3;
            }
            na3Var.c.j(obj4);
            i = -1;
            xbaVar = null;
        }
        di0 di0Var5 = (di0) o1dVar.q;
        if (di0Var5 != null) {
            usbVar.setValue(di0Var5);
            return woi.a;
        }
        ds.i("Could not convert the generated Commonmark Node into an ASTNode!");
        return null;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((iw1) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 1:
                return ((iw1) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 2:
                ((iw1) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 3:
                ((iw1) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 4:
                ((iw1) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 5:
                return ((iw1) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 6:
                return ((iw1) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 7:
                return ((iw1) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 8:
                ((iw1) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 9:
                return ((iw1) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 10:
                ((iw1) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 11:
                ((iw1) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 12:
                ((iw1) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ((iw1) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 14:
                ((iw1) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 15:
                ((iw1) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 16:
                return ((iw1) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 17:
                ((iw1) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 18:
                ((iw1) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 19:
                ((iw1) v((ja3) obj2, (usb) obj)).x(woiVar);
                return woiVar;
            case 20:
                ((iw1) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 21:
                return ((iw1) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 22:
                ((iw1) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 23:
                ((iw1) v((ja3) obj2, (wgb) obj)).x(woiVar);
                return woiVar;
            case 24:
                ((iw1) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 25:
                return ((iw1) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 26:
                ((iw1) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 27:
                ((iw1) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 28:
                ((iw1) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            default:
                ((iw1) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.z;
        Object obj3 = this.y;
        switch (b) {
            case 0:
                iw1 iw1Var = new iw1((byte) 0, ja3Var, obj3, obj2);
                iw1Var.x = obj;
                return iw1Var;
            case 1:
                iw1 iw1Var2 = new iw1((byte) 1, ja3Var, obj3, obj2);
                iw1Var2.x = obj;
                return iw1Var2;
            case 2:
                return new iw1((je0) this.x, (String) obj3, (e4a) obj2, ja3Var, (byte) 2);
            case 3:
                return new iw1((tj4) this.x, (Context) obj3, (b41) obj2, ja3Var, (byte) 3);
            case 4:
                iw1 iw1Var3 = new iw1((byte) 4, ja3Var, obj3, obj2);
                iw1Var3.x = obj;
                return iw1Var3;
            case 5:
                iw1 iw1Var4 = new iw1((byte) 5, ja3Var, obj3, obj2);
                iw1Var4.x = obj;
                return iw1Var4;
            case 6:
                return new iw1((String) this.x, (Context) obj3, (fu5) obj2, ja3Var, (byte) 6);
            case 7:
                iw1 iw1Var5 = new iw1((byte) 7, ja3Var, obj3, obj2);
                iw1Var5.x = obj;
                return iw1Var5;
            case 8:
                return new iw1((c46) this.x, (String) obj3, (byte[]) obj2, ja3Var, (byte) 8);
            case 9:
                vh9 vh9Var = wh9.Companion;
                iw1 iw1Var6 = new iw1((sc6) obj3, (de6) obj2, ja3Var);
                iw1Var6.x = obj;
                return iw1Var6;
            case 10:
                iw1 iw1Var7 = new iw1((byte) 10, ja3Var, obj3, obj2);
                iw1Var7.x = obj;
                return iw1Var7;
            case 11:
                iw1 iw1Var8 = new iw1((byte) 11, ja3Var, obj3, obj2);
                iw1Var8.x = obj;
                return iw1Var8;
            case 12:
                iw1 iw1Var9 = new iw1((byte) 12, ja3Var, obj3, obj2);
                iw1Var9.x = obj;
                return iw1Var9;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                iw1 iw1Var10 = new iw1((byte) 13, ja3Var, obj3, obj2);
                iw1Var10.x = obj;
                return iw1Var10;
            case 14:
                return new iw1((Context) this.x, (d28) obj3, (e4a) obj2, ja3Var, (byte) 14);
            case 15:
                return new iw1((s98) this.x, (Uri) obj3, (o1d) obj2, ja3Var, (byte) 15);
            case 16:
                iw1 iw1Var11 = new iw1((byte) 16, ja3Var, obj3, obj2);
                iw1Var11.x = obj;
                return iw1Var11;
            case 17:
                return new iw1((MainActivity) this.x, (e4a) obj3, (e4a) obj2, ja3Var, (byte) 17);
            case 18:
                return new iw1((m7a) this.x, (MainActivity) obj3, (e4a) obj2, ja3Var, (byte) 18);
            case 19:
                iw1 iw1Var12 = new iw1((byte) 19, ja3Var, obj3, obj2);
                iw1Var12.x = obj;
                return iw1Var12;
            case 20:
                return new iw1((Context) this.x, (l0a) obj3, (e4a) obj2, ja3Var, (byte) 20);
            case 21:
                iw1 iw1Var13 = new iw1((byte) 21, ja3Var, obj3, obj2);
                iw1Var13.x = obj;
                return iw1Var13;
            case 22:
                return new iw1((pxa) this.x, (e4a) obj3, (e4a) obj2, ja3Var, (byte) 22);
            case 23:
                iw1 iw1Var14 = new iw1((byte) 23, ja3Var, obj3, obj2);
                iw1Var14.x = obj;
                return iw1Var14;
            case 24:
                return new iw1((Context) this.x, (yec) obj3, (e4a) obj2, ja3Var, (byte) 24);
            case 25:
                iw1 iw1Var15 = new iw1((byte) 25, ja3Var, obj3, obj2);
                iw1Var15.x = obj;
                return iw1Var15;
            case 26:
                iw1 iw1Var16 = new iw1((byte) 26, ja3Var, obj3, obj2);
                iw1Var16.x = obj;
                return iw1Var16;
            case 27:
                return new iw1((List) obj3, (xtd) this.x, (e4a) obj2, ja3Var);
            case 28:
                return new iw1((dwg) this.x, (List) obj3, (xtd) obj2, ja3Var, (byte) 28);
            default:
                return new iw1((Context) this.x, (wzd) obj3, (e4a) obj2, ja3Var, (byte) 29);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [je0] */
    /* JADX WARN: Type inference failed for: r15v0, types: [ja3] */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r2v16, types: [fu5] */
    /* JADX WARN: Type inference failed for: r2v55, types: [d5g, e4a] */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        int i;
        Object value;
        Set setD1;
        Iterable iterableQ1;
        String strZ;
        Object value2;
        Object value3;
        byte b = this.w;
        ?? bm5Var = 0;
        lt7 lt7Var = null;
        int i2 = 0;
        woi woiVar = woi.a;
        Object obj2 = this.y;
        Object obj3 = this.z;
        switch (b) {
            case 0:
                t3a t3aVar = (t3a) this.x;
                d26.N(obj);
                t3aVar.e(tw1.i, ql2.R0((List) obj2, ",", null, null, null, 62));
                t3aVar.e(tw1.l, ql2.R0((List) obj3, ",", null, null, null, 62));
                return woiVar;
            case 1:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("SELECT backend_id FROM collected_items WHERE remote_confirmed = 1 AND item_media_type = ?");
                try {
                    jjdVarF0.A(1, ((wh9) obj3).name());
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        arrayList.add(jjdVarF0.L(0));
                    }
                    jjdVarF0.close();
                    return arrayList;
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            case 2:
                e4a e4aVar = (e4a) obj3;
                d26.N(obj);
                ?? r0 = (je0) this.x;
                String str = (String) obj2;
                int iIndexOf = r0.indexOf(str);
                if (iIndexOf >= 0) {
                    int i3 = iIndexOf + 1;
                    while (i2 < i3) {
                        r0.removeFirst();
                        i2++;
                    }
                } else {
                    r0.clear();
                    if (!e77.i(str, ((c4h) e4aVar.getValue()).a.t)) {
                        int length = str.length();
                        e4aVar.setValue(new c4h(4, ual.c(length, length), str));
                    }
                }
                return woiVar;
            case 3:
                d26.N(obj);
                tj4 tj4Var = (tj4) this.x;
                switch (tj4Var == null ? -1 : lj4.a[tj4Var.ordinal()]) {
                    case -1:
                        return woiVar;
                    case 0:
                    default:
                        qp3.c();
                        return null;
                    case 1:
                        i = R.string.backups_drive_downloaded;
                        break;
                    case 2:
                        i = R.string.backups_drive_download_failed;
                        break;
                    case 3:
                        i = R.string.backups_drive_restored;
                        break;
                    case 4:
                        i = R.string.backups_drive_restore_failed;
                        break;
                    case 5:
                        i = R.string.backups_drive_delete_failed;
                        break;
                    case 6:
                        i = R.string.backups_drive_busy;
                        break;
                }
                Toast.makeText((Context) obj2, i, 0).show();
                n5g n5gVar = ((b41) obj3).c;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, uj4.a((uj4) value, null, null, null, false, null, false, false, null, 127)));
                return woiVar;
            case 4:
                hc3 hc3Var = (hc3) this.x;
                d26.N(obj);
                int i4 = r8e.a;
                q8e q8eVar = new q8e(4);
                ut5 ut5Var = (ut5) obj3;
                Iterator it = ((List) obj2).iterator();
                while (it.hasNext()) {
                    i53.A(hc3Var, null, null, new ji(q8eVar, ut5Var, (String) it.next(), (ja3) null), 3);
                }
                return woiVar;
            case 5:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("SELECT backend_id FROM favourite_items WHERE remote_confirmed = 1 AND item_media_type = ?");
                try {
                    jjdVarF1.A(1, hi2.j((wh9) obj3));
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF1.Z()) {
                        arrayList2.add(jjdVarF1.L(0));
                    }
                    jjdVarF1.close();
                    return arrayList2;
                } catch (Throwable th2) {
                    jjdVarF1.close();
                    throw th2;
                }
            case 6:
                d26.N(obj);
                String str2 = (String) this.x;
                if (str2 != null) {
                    Toast.makeText((Context) obj2, str2, 0).show();
                    ((gt5) ((fu5) obj3)).j(f55.a);
                }
                return woiVar;
            case 7:
                bjd bjdVar3 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF2 = bjdVar3.f0("SELECT * FROM followed_lists WHERE list_backend_id = ?");
                try {
                    jjdVarF2.A(1, (String) obj2);
                    int iP = dtk.p(jjdVarF2, "list_backend_id");
                    int iP2 = dtk.p(jjdVarF2, "owner_slug");
                    int iP3 = dtk.p(jjdVarF2, "owner_username");
                    int iP4 = dtk.p(jjdVarF2, "list_name");
                    int iP5 = dtk.p(jjdVarF2, "description");
                    int iP6 = dtk.p(jjdVarF2, "privacy");
                    int iP7 = dtk.p(jjdVarF2, "item_count");
                    int iP8 = dtk.p(jjdVarF2, "followed_at");
                    int iP9 = dtk.p(jjdVarF2, "list_updated_at");
                    int iP10 = dtk.p(jjdVarF2, "poster_urls");
                    int iP11 = dtk.p(jjdVarF2, "new_items");
                    int iP12 = dtk.p(jjdVarF2, "locked_reason");
                    int iP13 = dtk.p(jjdVarF2, "list_type");
                    if (jjdVarF2.Z()) {
                        String strL = jjdVarF2.L(iP);
                        String strL2 = jjdVarF2.L(iP2);
                        String strL3 = jjdVarF2.isNull(iP3) ? null : jjdVarF2.L(iP3);
                        String strL4 = jjdVarF2.L(iP4);
                        String strL5 = jjdVarF2.isNull(iP5) ? null : jjdVarF2.L(iP5);
                        String strL6 = jjdVarF2.isNull(iP6) ? null : jjdVarF2.L(iP6);
                        int i5 = (int) jjdVarF2.getLong(iP7);
                        String strL7 = jjdVarF2.L(iP8);
                        String strL8 = jjdVarF2.isNull(iP9) ? null : jjdVarF2.L(iP9);
                        String strL9 = jjdVarF2.isNull(iP10) ? null : jjdVarF2.L(iP10);
                        hi2 hi2Var = ((am5) obj3).c;
                        bm5Var = new bm5(strL, strL2, strL3, strL4, strL5, strL6, i5, strL7, strL8, hi2.p(strL9), (int) jjdVarF2.getLong(iP11), jjdVarF2.isNull(iP12) ? null : jjdVarF2.L(iP12), jjdVarF2.isNull(iP13) ? null : jjdVarF2.L(iP13));
                    }
                    return bm5Var;
                } finally {
                    jjdVarF2.close();
                }
            case 8:
                d26.N(obj);
                c46 c46Var = (c46) this.x;
                d46 d46Var = c46Var.e;
                String str3 = (String) obj2;
                byte[] bArr = (byte[]) obj3;
                c46Var.h.getClass();
                d46Var.getClass();
                ef8 ef8Var = d46.a;
                str3.getClass();
                gi4 gi4VarA = d46.a(str3);
                try {
                    List listE = d46.e(gi4VarA);
                    ArrayList arrayList3 = new ArrayList(rl2.t0(listE, 10));
                    Iterator it2 = listE.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(((ni4) it2.next()).b);
                    }
                    setD1 = ql2.D1(arrayList3);
                    break;
                } catch (Exception e) {
                    leg.X0(ef8Var.a, null, "Drive name lookup failed: ".concat(e.getClass().getSimpleName()), false);
                    setD1 = tp4.q;
                }
                gu3 gu3Var = gu3.a;
                String strW = yy1.W(gu3.A(), setD1);
                va5 va5Var = new va5();
                va5Var.o(strW);
                va5Var.p(bn1.N("appDataFolder"));
                Map mapSingletonMap = Collections.singletonMap("appVersion", "2.2.114");
                mapSingletonMap.getClass();
                va5Var.q(mapSingletonMap);
                zr1 zr1Var = new zr1("application/gzip", bArr, bArr.length);
                String strQ = tb2.q(new StringBuilder("/upload/"), gi4VarA.c, "files");
                fb7 fb7Var = new fb7(lyb.U, va5Var);
                fb7Var.e = Collections.unmodifiableSet((HashSet) gi4VarA.e.t).isEmpty() ? null : "data";
                ci4 ci4Var = new ci4(gi4VarA, "POST", strQ, fb7Var, va5.class);
                gi4 gi4Var = ci4Var.v;
                oj8 oj8Var = gi4Var.a;
                String str4 = gi4Var.d;
                jp6 v1Var = (jp6) oj8Var.u;
                if (str4 != null) {
                    v1Var = v1Var == null ? new v1(str4, false) : new j27((Object) v1Var, (Object) str4, (byte) 2);
                }
                be9 be9Var = new be9(zr1Var, (yq6) oj8Var.t, v1Var);
                ci4Var.B = be9Var;
                String str5 = ci4Var.w;
                qgl.q(str5.equals("POST") || str5.equals("PUT") || str5.equals("PATCH"));
                be9Var.g = str5;
                fb7 fb7Var2 = ci4Var.y;
                if (fb7Var2 != null) {
                    ci4Var.B.d = fb7Var2;
                }
                ci4Var.n("id");
                ci4Var.f();
                ef8Var.getClass();
                try {
                    List listE2 = d46.e(gi4VarA);
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj4 : listE2) {
                        if (!((ni4) obj4).f) {
                            arrayList4.add(obj4);
                        }
                    }
                    Iterator it3 = ql2.G0(sy1.X(arrayList4), 10).iterator();
                    while (it3.hasNext()) {
                        new di4(new vjk(gi4VarA), ((ni4) it3.next()).a).f();
                        break;
                    }
                } catch (Exception e2) {
                    leg.X0(ef8Var.a, null, "Drive prune failed: ".concat(e2.getClass().getSimpleName()), false);
                }
                return woiVar;
            case 9:
                bjd bjdVar4 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF3 = bjdVar4.f0("SELECT backend_id FROM hidden_items WHERE section = ? AND media_type = ?");
                try {
                    jjdVarF3.A(1, ((de6) obj3).name());
                    vh9 vh9Var = wh9.Companion;
                    jjdVarF3.A(2, "SHOW");
                    ArrayList arrayList5 = new ArrayList();
                    while (jjdVarF3.Z()) {
                        arrayList5.add(jjdVarF3.L(0));
                    }
                    jjdVarF3.close();
                    return arrayList5;
                } catch (Throwable th3) {
                    jjdVarF3.close();
                    throw th3;
                }
            case 10:
                hc3 hc3Var2 = (hc3) this.x;
                d26.N(obj);
                i53.A(hc3Var2, null, null, new om1((yz) obj2, bm5Var, (byte) 7), 3);
                i53.A(hc3Var2, null, null, new om1((yz) obj3, bm5Var, (byte) 8), 3);
                return woiVar;
            case 11:
                t3a t3aVar2 = (t3a) this.x;
                d26.N(obj);
                kb0 kb0Var = (kb0) obj2;
                t3aVar2.e(hg7.g, kb0Var.q);
                t3aVar2.f(s06.p((wv0) obj3), kb0Var.q);
                return woiVar;
            case 12:
                t3a t3aVar3 = (t3a) this.x;
                d26.N(obj);
                qpb qpbVar = hg7.g;
                t3aVar3.getClass();
                t3aVar3.f(s06.p((wv0) obj2), (String) obj3);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                bjd bjdVar5 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF4 = bjdVar5.f0("SELECT * FROM liked_lists WHERE list_backend_id = ?");
                try {
                    jjdVarF4.A(1, (String) obj2);
                    int iP14 = dtk.p(jjdVarF4, "list_backend_id");
                    int iP15 = dtk.p(jjdVarF4, "owner_slug");
                    int iP16 = dtk.p(jjdVarF4, "owner_username");
                    int iP17 = dtk.p(jjdVarF4, "list_name");
                    int iP18 = dtk.p(jjdVarF4, "list_slug");
                    int iP19 = dtk.p(jjdVarF4, "description");
                    int iP20 = dtk.p(jjdVarF4, "privacy");
                    int iP21 = dtk.p(jjdVarF4, "item_count");
                    int iP22 = dtk.p(jjdVarF4, "liked_at");
                    int iP23 = dtk.p(jjdVarF4, "list_updated_at");
                    int iP24 = dtk.p(jjdVarF4, "poster_urls");
                    if (jjdVarF4.Z()) {
                        String strL10 = jjdVarF4.L(iP14);
                        String strL11 = jjdVarF4.L(iP15);
                        String strL12 = jjdVarF4.isNull(iP16) ? null : jjdVarF4.L(iP16);
                        String strL13 = jjdVarF4.L(iP17);
                        String strL14 = jjdVarF4.isNull(iP18) ? null : jjdVarF4.L(iP18);
                        String strL15 = jjdVarF4.isNull(iP19) ? null : jjdVarF4.L(iP19);
                        String strL16 = jjdVarF4.isNull(iP20) ? null : jjdVarF4.L(iP20);
                        int i6 = (int) jjdVarF4.getLong(iP21);
                        String strL17 = jjdVarF4.L(iP22);
                        String strL18 = jjdVarF4.isNull(iP23) ? null : jjdVarF4.L(iP23);
                        String strL19 = jjdVarF4.isNull(iP24) ? null : jjdVarF4.L(iP24);
                        hi2 hi2Var2 = ((jt7) obj3).c;
                        lt7Var = new lt7(strL10, strL11, strL12, strL13, strL14, strL15, strL16, i6, strL17, strL18, hi2.p(strL19));
                    }
                    return lt7Var;
                } finally {
                    jjdVarF4.close();
                }
            case 14:
                d26.N(obj);
                zk4 zk4Var = a18.a;
                if (((ix4) ((e4a) obj3).getValue()).l) {
                    Toast.makeText((Context) this.x, R.string.rewatch_same_minute, 0).show();
                    ((d28) obj2).l.e();
                }
                return woiVar;
            case 15:
                d26.N(obj);
                s98 s98Var = (s98) this.x;
                String str6 = (String) ((o1d) obj3).q;
                ef8 ef8Var2 = s98.g;
                s98Var.getClass();
                z1d z1dVar = n98.a;
                ArrayList arrayListE = s98Var.e((Uri) obj2);
                if (arrayListE.size() <= 5) {
                    iterableQ1 = mp4.q;
                } else {
                    ArrayList arrayList6 = new ArrayList();
                    int size = arrayListE.size();
                    while (i2 < size) {
                        Object obj5 = arrayListE.get(i2);
                        i2++;
                        if (!((m98) obj5).b.equals(str6)) {
                            arrayList6.add(obj5);
                        }
                    }
                    iterableQ1 = ql2.q1(ql2.n1(arrayList6, new n75((byte) 22)), arrayListE.size() - 5);
                }
                Iterator it4 = iterableQ1.iterator();
                while (it4.hasNext()) {
                    try {
                        DocumentsContract.deleteDocument(s98Var.b.getContentResolver(), ((m98) it4.next()).a);
                    } catch (Throwable th4) {
                        leg.g0(s98.g.a, "Failed to prune old backup", th4);
                    }
                }
                return woiVar;
            case 16:
                hc3 hc3Var3 = (hc3) this.x;
                d26.N(obj);
                omb ombVar = (omb) obj2;
                o0h o0hVar = (o0h) obj3;
                gb3 gb3Var = new gb3(ombVar, o0hVar, bm5Var, (byte) 1);
                lc3 lc3Var = lc3.v;
                i53.A(hc3Var3, null, lc3Var, gb3Var, 1);
                return i53.A(hc3Var3, null, lc3Var, new gb3(ombVar, o0hVar, bm5Var, (byte) 2), 1);
            case 17:
                e4a e4aVar2 = (e4a) obj3;
                d26.N(obj);
                int i7 = MainActivity.M0;
                if (!((Boolean) ((e4a) obj2).getValue()).booleanValue() && !((Boolean) e4aVar2.getValue()).booleanValue()) {
                    e4aVar2.setValue(Boolean.TRUE);
                    ((MainActivity) this.x).s().b(new ap(bp.t));
                }
                return woiVar;
            case 18:
                ?? r2 = (e4a) obj3;
                d26.N(obj);
                uc2 uc2Var = (uc2) ql2.T0(((m7a) this.x).e);
                if (uc2Var != null && (strZ = v76.Z(uc2Var)) != null) {
                    int i8 = MainActivity.M0;
                    if (!strZ.equals((String) r2.getValue())) {
                        r2.setValue(strZ);
                        ((MainActivity) obj2).s().b(new fp(strZ));
                    }
                }
                return woiVar;
            case 19:
                return z(obj);
            case 20:
                d26.N(obj);
                if (((nz9) ((e4a) obj3).getValue()).a) {
                    Toast.makeText((Context) this.x, R.string.rewatch_same_minute, 0).show();
                    n5g n5gVar2 = ((l0a) obj2).K;
                    do {
                        value2 = n5gVar2.getValue();
                    } while (!n5gVar2.i(value2, nz9.a((nz9) value2, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -2, -1, 4194303)));
                }
                return woiVar;
            case 21:
                return A(obj);
            case 22:
                d26.N(obj);
                if (!((pxa) this.x).f) {
                    ((e4a) obj2).setValue(Boolean.FALSE);
                    ((e4a) obj3).setValue(null);
                }
                return woiVar;
            case 23:
                wgb wgbVar = (wgb) this.x;
                d26.N(obj);
                Context context = (Context) obj2;
                List list = wgbVar.f;
                String str7 = wgbVar.d;
                boolean z = wgbVar.b;
                int i9 = wgbVar.a;
                String string = context.getString(R.string.notification_person_release_with, ql2.R0(list, ", ", null, null, null, 62));
                string.getClass();
                Integer num = wgbVar.e;
                fhb fhbVar = (fhb) obj3;
                if (num != null) {
                    int iHashCode = ("person_season_" + i9 + "_" + num).hashCode() & Integer.MAX_VALUE;
                    String strC = bjb.C(i9, "cinopsys://show?tmdb=");
                    String string2 = context.getString(R.string.notification_person_release_season, num, str7);
                    string2.getClass();
                    ef8 ef8Var3 = fhb.c;
                    fhbVar.a(iHashCode, strC, string2, string);
                } else {
                    int iHashCode2 = ("person_release_" + z + "_" + i9).hashCode() & Integer.MAX_VALUE;
                    String str8 = "cinopsys://" + (z ? "movie" : "show") + "?tmdb=" + i9;
                    String string3 = context.getString(z ? R.string.notification_person_release_movie : wgbVar.c ? R.string.notification_person_release_episode : R.string.notification_person_release_show, str7);
                    string3.getClass();
                    ef8 ef8Var4 = fhb.c;
                    fhbVar.a(iHashCode2, str8, string3, string);
                }
                return woiVar;
            case 24:
                return B(obj);
            case 25:
                return C(obj);
            case 26:
                return E(obj);
            case 27:
                return F(obj);
            case 28:
                return G(obj);
            default:
                d26.N(obj);
                zk4 zk4Var2 = syd.a;
                if (((tyd) ((e4a) obj3).getValue()).a) {
                    Toast.makeText((Context) this.x, R.string.rewatch_same_minute, 0).show();
                    n5g n5gVar3 = ((wzd) obj2).z;
                    do {
                        value3 = n5gVar3.getValue();
                    } while (!n5gVar3.i(value3, tyd.a((tyd) value3, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, null, false, null, null, null, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -2, -1, 536870911)));
                }
                return woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iw1(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
        this.z = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iw1(Object obj, Object obj2, Object obj3, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.x = obj;
        this.y = obj2;
        this.z = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iw1(List list, xtd xtdVar, e4a e4aVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 27;
        this.y = list;
        this.x = xtdVar;
        this.z = e4aVar;
    }
}
