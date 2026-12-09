package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ixa implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ e4a t;

    public /* synthetic */ ixa(e4a e4aVar, byte b) {
        this.q = b;
        this.t = e4aVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        int i = 0;
        woi woiVar = woi.a;
        e4a e4aVar = this.t;
        switch (b) {
            case 0:
                String str = (String) obj;
                str.getClass();
                ((ut5) e4aVar.getValue()).p(str, null);
                return woiVar;
            case 1:
                String str2 = (String) obj;
                str2.getClass();
                ((ut5) e4aVar.getValue()).p(str2, null);
                return woiVar;
            case 2:
                String str3 = (String) obj;
                str3.getClass();
                ((gt5) e4aVar.getValue()).j(str3);
                return woiVar;
            case 3:
                fc5 fc5Var = (fc5) obj;
                fc5Var.getClass();
                ((gt5) e4aVar.getValue()).j(fc5Var);
                return woiVar;
            case 4:
                a57 a57Var = (a57) obj;
                long j = a57Var.a;
                e4aVar.setValue(a57Var);
                return woiVar;
            case 5:
                String str4 = (String) obj;
                str4.getClass();
                StringBuilder sb = new StringBuilder();
                int length = str4.length();
                while (i < length) {
                    char cCharAt = str4.charAt(i);
                    if (Character.isDigit(cCharAt)) {
                        sb.append(cCharAt);
                    }
                    i++;
                }
                e4aVar.setValue(xcg.x1(3, sb.toString()));
                return woiVar;
            case 6:
                String str5 = (String) obj;
                str5.getClass();
                StringBuilder sb2 = new StringBuilder();
                int length2 = str5.length();
                while (i < length2) {
                    char cCharAt2 = str5.charAt(i);
                    if (Character.isDigit(cCharAt2)) {
                        sb2.append(cCharAt2);
                    }
                    i++;
                }
                e4aVar.setValue(xcg.x1(4, sb2.toString()));
                return woiVar;
            case 7:
                e4aVar.setValue((dh7) obj);
                return woiVar;
            case 8:
                ((Float) obj).getClass();
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 9:
                pgb pgbVar = (pgb) obj;
                pgbVar.getClass();
                e4aVar.setValue(pgbVar);
                return woiVar;
            case 10:
                za8 za8Var = (za8) obj;
                za8Var.getClass();
                e4aVar.setValue(za8Var);
                return woiVar;
            case 11:
                za8 za8Var2 = (za8) obj;
                za8Var2.getClass();
                e4aVar.setValue(za8Var2);
                return woiVar;
            case 12:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                e4aVar.setValue(bool);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                Boolean bool2 = (Boolean) obj;
                bool2.getClass();
                e4aVar.setValue(bool2);
                return woiVar;
            case 14:
                hai haiVar = (hai) obj;
                haiVar.getClass();
                e4aVar.setValue(haiVar);
                return woiVar;
            case 15:
                l1i l1iVar = (l1i) obj;
                l1iVar.getClass();
                e4aVar.setValue(l1iVar);
                return woiVar;
            case 16:
                Float f = (Float) obj;
                f.getClass();
                return Float.valueOf(((Number) ((gt5) e4aVar.getValue()).j(f)).floatValue());
            case 17:
                if9 if9Var = (if9) obj;
                if9Var.getClass();
                e4aVar.setValue(aab.s0(if9Var));
                return woiVar;
            case 18:
                ((Float) obj).getClass();
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 19:
                pgb pgbVar2 = (pgb) obj;
                pgbVar2.getClass();
                e4aVar.setValue(pgbVar2);
                return woiVar;
            case 20:
                za8 za8Var3 = (za8) obj;
                za8Var3.getClass();
                e4aVar.setValue(za8Var3);
                return woiVar;
            case 21:
                za8 za8Var4 = (za8) obj;
                za8Var4.getClass();
                e4aVar.setValue(za8Var4);
                return woiVar;
            case 22:
                l1i l1iVar2 = (l1i) obj;
                l1iVar2.getClass();
                e4aVar.setValue(l1iVar2);
                return woiVar;
            case 23:
                hai haiVar2 = (hai) obj;
                haiVar2.getClass();
                e4aVar.setValue(haiVar2);
                return woiVar;
            case 24:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                e4aVar.setValue(bool3);
                return woiVar;
            case 25:
                String str6 = (String) obj;
                str6.getClass();
                e4aVar.setValue(str6);
                return woiVar;
            case 26:
                Boolean bool4 = (Boolean) obj;
                bool4.booleanValue();
                e4aVar.setValue(bool4);
                return woiVar;
            case 27:
                Boolean bool5 = (Boolean) obj;
                bool5.booleanValue();
                e4aVar.setValue(bool5);
                return woiVar;
            case 28:
                Boolean bool6 = (Boolean) obj;
                bool6.booleanValue();
                e4aVar.setValue(bool6);
                return woiVar;
            default:
                kf0 kf0Var = (kf0) obj;
                kf0Var.getClass();
                e4aVar.setValue(kf0Var);
                return woiVar;
        }
    }
}
