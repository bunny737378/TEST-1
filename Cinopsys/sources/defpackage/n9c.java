package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n9c implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt5 t;

    public /* synthetic */ n9c(gt5 gt5Var, byte b) {
        this.q = b;
        this.t = gt5Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        gt5 gt5Var = this.t;
        switch (b) {
            case 0:
                y0e y0eVar = (y0e) obj;
                y0eVar.getClass();
                gt5Var.j(new j2c(y0eVar));
                return woiVar;
            case 1:
                y0e y0eVar2 = (y0e) obj;
                y0eVar2.getClass();
                gt5Var.j(new j2c(y0eVar2));
                return woiVar;
            case 2:
                Integer num = (Integer) obj;
                num.intValue();
                gt5Var.j(num);
                return woiVar;
            case 3:
                jjd jjdVar = (jjd) obj;
                jjdVar.getClass();
                gt5Var.j(new li1(jjdVar));
                return woiVar;
            case 4:
                gt5Var.j(gk7.I(((Integer) obj).intValue()));
                return woiVar;
            case 5:
                String str = (String) obj;
                str.getClass();
                gt5Var.j(new ewd(str));
                return woiVar;
            case 6:
                gt5Var.j(new uvd(((Integer) obj).intValue()));
                return woiVar;
            case 7:
                gt5Var.j(new fwd(((Integer) obj).intValue()));
                return woiVar;
            case 8:
                gt5Var.j(new svd(((Integer) obj).intValue()));
                return woiVar;
            case 9:
                gt5Var.j(new hwd(((Integer) obj).intValue()));
                return woiVar;
            case 10:
                gt5Var.j(new gwd(((Integer) obj).intValue()));
                return woiVar;
            case 11:
                gt5Var.j(new swd(((Integer) obj).intValue()));
                return woiVar;
            case 12:
                gt5Var.j(new wvd(((Integer) obj).intValue()));
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                gt5Var.j(new twd(((Integer) obj).intValue()));
                return woiVar;
            case 14:
                String str2 = (String) obj;
                str2.getClass();
                gt5Var.j(new xwd(str2));
                return woiVar;
            case 15:
                gt5Var.j(Integer.valueOf((int) (((a57) obj).a & 4294967295L)));
                return woiVar;
            case 16:
                nx4 nx4Var = (nx4) obj;
                nx4Var.getClass();
                gt5Var.j(new ove(nx4Var));
                return woiVar;
            case 17:
                nx4 nx4Var2 = (nx4) obj;
                nx4Var2.getClass();
                gt5Var.j(new ove(nx4Var2));
                return woiVar;
            case 18:
                String str3 = (String) obj;
                str3.getClass();
                gt5Var.j(new kve(str3));
                return woiVar;
            case 19:
                String str4 = (String) obj;
                str4.getClass();
                gt5Var.j(new lve(str4));
                return woiVar;
            case 20:
                vuf vufVar = (vuf) obj;
                gt5Var.j(new ti2(vuf.b(vufVar.a), vuf.a(vufVar.a)));
                return woiVar;
            case 21:
                gt5Var.j(new i34((xs9) xs9.v.get(((Integer) obj).intValue())));
                return woiVar;
            case 22:
                gt5Var.j(new b34(((Integer) obj).intValue()));
                return woiVar;
            case 23:
                Integer num2 = (Integer) obj;
                num2.getClass();
                float f = ((cf4) gt5Var.j(num2)).q + 52.0f + 0.0f;
                float f2 = jlg.a;
                return new ef4((((long) Float.floatToRawIntBits((f + f2) + 0.0f)) << 32) | (((long) Float.floatToRawIntBits((176.0f - f2) + 0.0f)) & 4294967295L));
            case 24:
                Integer num3 = (Integer) obj;
                num3.getClass();
                float f3 = ((cf4) gt5Var.j(num3)).q + 52.0f + 0.0f;
                float f4 = jlg.a;
                return new ef4((((long) Float.floatToRawIntBits((f3 + f4) + 0.0f)) << 32) | (((long) Float.floatToRawIntBits((176.0f - f4) + 0.0f)) & 4294967295L));
            default:
                dh7 dh7Var = (dh7) obj;
                dh7Var.getClass();
                gt5Var.j(qgl.g(i53.H(dh7Var), d26.P(dh7Var.a())));
                return woiVar;
        }
    }
}
