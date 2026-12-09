package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j15 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ e4a t;
    public final /* synthetic */ e4a u;

    public /* synthetic */ j15(e4a e4aVar, e4a e4aVar2, byte b) {
        this.q = b;
        this.t = e4aVar;
        this.u = e4aVar2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.u;
        e4a e4aVar2 = this.t;
        switch (b) {
            case 0:
                u4h u4hVar = (u4h) obj;
                u4hVar.getClass();
                if (!((Boolean) e4aVar2.getValue()).booleanValue()) {
                    e4aVar.setValue(Boolean.valueOf(u4hVar.f()));
                }
                return woiVar;
            case 1:
                gj0 gj0Var = (gj0) obj;
                gj0Var.getClass();
                long jH = gj0Var.a.h();
                ysf ysfVar = jH != 9205357640488583168L ? new ysf(jH) : null;
                e4aVar2.setValue(new ysf(ysfVar != null ? ysfVar.a : 0L));
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            case 2:
                Object obj2 = (sm1) obj;
                obj2.getClass();
                e4aVar2.setValue(Boolean.TRUE);
                e4aVar.setValue(obj2);
                return woiVar;
            case 3:
                Object obj3 = (sh9) obj;
                obj3.getClass();
                e4aVar2.setValue(Boolean.TRUE);
                e4aVar.setValue(obj3);
                return woiVar;
            case 4:
                u4h u4hVar2 = (u4h) obj;
                u4hVar2.getClass();
                if (!((Boolean) e4aVar2.getValue()).booleanValue()) {
                    e4aVar.setValue(Boolean.valueOf(u4hVar2.f()));
                }
                return woiVar;
            case 5:
                rvb rvbVar = (rvb) obj;
                rvbVar.getClass();
                if (rvbVar.l) {
                    e4aVar2.setValue(rvbVar.h());
                } else {
                    e4aVar.setValue(rvbVar.g());
                }
                return woiVar;
            case 6:
                rvb rvbVar2 = (rvb) obj;
                rvbVar2.getClass();
                if (rvbVar2.l) {
                    e4aVar2.setValue(rvbVar2.h());
                } else {
                    e4aVar.setValue(rvbVar2.g());
                }
                return woiVar;
            case 7:
                rvb rvbVar3 = (rvb) obj;
                rvbVar3.getClass();
                if (rvbVar3.l) {
                    e4aVar2.setValue(rvbVar3.h());
                } else {
                    e4aVar.setValue(rvbVar3.g());
                }
                return woiVar;
            case 8:
                rvb rvbVar4 = (rvb) obj;
                rvbVar4.getClass();
                if (rvbVar4.l) {
                    e4aVar2.setValue(rvbVar4.h());
                } else {
                    e4aVar.setValue(rvbVar4.g());
                }
                return woiVar;
            case 9:
                rvb rvbVar5 = (rvb) obj;
                rvbVar5.getClass();
                if (rvbVar5.l) {
                    e4aVar2.setValue(rvbVar5.h());
                } else {
                    e4aVar.setValue(rvbVar5.g());
                }
                return woiVar;
            case 10:
                rvb rvbVar6 = (rvb) obj;
                rvbVar6.getClass();
                if (rvbVar6.l) {
                    e4aVar2.setValue(rvbVar6.h());
                } else {
                    e4aVar.setValue(rvbVar6.g());
                }
                return woiVar;
            case 11:
                rvb rvbVar7 = (rvb) obj;
                rvbVar7.getClass();
                if (rvbVar7.l) {
                    e4aVar2.setValue(rvbVar7.h());
                } else {
                    e4aVar.setValue(rvbVar7.g());
                }
                return woiVar;
            case 12:
                rvb rvbVar8 = (rvb) obj;
                rvbVar8.getClass();
                if (rvbVar8.l) {
                    e4aVar2.setValue(rvbVar8.h());
                } else {
                    e4aVar.setValue(rvbVar8.g());
                }
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                qh9 qh9Var = (qh9) obj;
                qh9Var.getClass();
                int iOrdinal = qh9Var.b.ordinal();
                if (iOrdinal == 0) {
                    e4aVar2.setValue(qh9Var);
                } else if (iOrdinal == 1) {
                    e4aVar.setValue(qh9Var);
                }
                return woiVar;
            case 14:
                zr7 zr7Var = (zr7) obj;
                zr7Var.getClass();
                boolean z = zr7Var instanceof wr7;
                zs6 zs6Var = zs6.v;
                if (z) {
                    wr7 wr7Var = (wr7) zr7Var;
                    String str = wr7Var.a;
                    wh9 wh9Var = wh9.t;
                    String str2 = wr7Var.c;
                    Integer num = wr7Var.d;
                    String str3 = wr7Var.f;
                    String str4 = wr7Var.e;
                    zi8 zi8Var = new zi8();
                    Integer num2 = wr7Var.b;
                    if (num2 != null) {
                        zi8Var.put(zs6Var, String.valueOf(num2.intValue()));
                    }
                    e4aVar2.setValue(new qh9(str, wh9Var, str2, num, str3, str4, null, null, false, zi8Var.b(), null, null, null, null, null, null, null, 130048));
                } else if (zr7Var instanceof yr7) {
                    yr7 yr7Var = (yr7) zr7Var;
                    String str5 = yr7Var.a;
                    wh9 wh9Var2 = wh9.u;
                    String str6 = yr7Var.c;
                    Integer num3 = yr7Var.d;
                    String str7 = yr7Var.g;
                    String str8 = yr7Var.f;
                    boolean z2 = yr7Var.h;
                    zi8 zi8Var2 = new zi8();
                    Integer num4 = yr7Var.b;
                    if (num4 != null) {
                        zi8Var2.put(zs6Var, String.valueOf(num4.intValue()));
                    }
                    e4aVar.setValue(new qh9(str5, wh9Var2, str6, num3, str7, str8, null, null, z2, zi8Var2.b(), null, null, null, null, yr7Var.e, null, null, 113664));
                } else if (!(zr7Var instanceof xr7) && !(zr7Var instanceof vr7)) {
                    qp3.c();
                    return null;
                }
                return woiVar;
            case 15:
                nx4 nx4Var = (nx4) obj;
                nx4Var.getClass();
                int i = nx4Var.a;
                String str9 = nx4Var.f;
                wh9 wh9Var3 = wh9.w;
                String strC = nx4Var.b;
                if (strC == null) {
                    strC = bjb.C(i, "Episode ");
                }
                Integer num5 = ((tyd) e4aVar2.getValue()).l;
                Double d = nx4Var.i;
                String str10 = nx4Var.h;
                String str11 = ((tyd) e4aVar2.getValue()).n;
                Integer numValueOf = Integer.valueOf(nx4Var.e);
                Integer numValueOf2 = Integer.valueOf(i);
                String str12 = ((tyd) e4aVar2.getValue()).b;
                Integer num6 = ((tyd) e4aVar2.getValue()).k0;
                String str13 = ((tyd) e4aVar2.getValue()).j;
                ea8 ea8Var = nx4Var.c;
                e4aVar.setValue(new snc(str9, wh9Var3, strC, null, num5, d, null, null, mp4.q, str10, str11, null, null, null, null, false, null, null, null, null, numValueOf, numValueOf2, str12, num6, str13, jsh.q, null, d3j.q, ea8Var != null ? ea8Var.toString() : null, false, null, false, null, false, false, null, false, false, false, -1643610104, -10, 63));
                return woiVar;
            case 16:
                Object obj4 = (boe) obj;
                obj4.getClass();
                if (((Boolean) e4aVar2.getValue()).booleanValue() && ((boe) e4aVar.getValue()) == obj4) {
                    e4aVar2.setValue(Boolean.FALSE);
                } else {
                    e4aVar.setValue(obj4);
                    e4aVar2.setValue(Boolean.TRUE);
                }
                return woiVar;
            default:
                u4h u4hVar3 = (u4h) obj;
                u4hVar3.getClass();
                if (!((Boolean) e4aVar2.getValue()).booleanValue()) {
                    e4aVar.setValue(Boolean.valueOf(u4hVar3.f()));
                }
                return woiVar;
        }
    }
}
