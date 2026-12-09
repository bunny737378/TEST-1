package defpackage;

import java.io.BufferedReader;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u65 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt5 t;

    public /* synthetic */ u65(gt5 gt5Var, byte b) {
        this.q = b;
        this.t = gt5Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:54:0x0148  */
    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        Object tx9Var;
        byte b = this.q;
        Object exdVar = null;
        woi woiVar = woi.a;
        gt5 gt5Var = this.t;
        switch (b) {
            case 0:
                String str = (String) obj;
                str.getClass();
                gt5Var.j(new s55(str));
                return woiVar;
            case 1:
                w35 w35Var = (w35) obj;
                w35Var.getClass();
                gt5Var.j(new o55(w35Var));
                return woiVar;
            case 2:
                BufferedReader bufferedReader = (BufferedReader) obj;
                bufferedReader.getClass();
                gt5Var.j(h7e.a0(bufferedReader));
                return woiVar;
            case 3:
                uhi uhiVar = (uhi) obj;
                if (uhiVar instanceof jw5) {
                    return Boolean.valueOf(((Boolean) gt5Var.j(((jw5) uhiVar).G)).booleanValue());
                }
                ds.r("Node is not a GestureNode instance");
                return null;
            case 4:
                ((al7) obj).getClass();
                throw null;
            case 5:
                ((yn7) obj).getClass();
                gt5Var.j(0);
                return woiVar;
            case 6:
                String str2 = (String) obj;
                str2.getClass();
                gt5Var.j(new zw9(str2));
                return woiVar;
            case 7:
                String str3 = (String) obj;
                str3.getClass();
                gt5Var.j(new px9(str3));
                return woiVar;
            case 8:
                k3b k3bVar = (k3b) obj;
                k3bVar.getClass();
                gt5Var.j(k3bVar.q);
                return woiVar;
            case 9:
                bea beaVar = (bea) obj;
                beaVar.getClass();
                wh9 wh9Var = beaVar.b;
                String str4 = beaVar.c;
                switch (wh9Var.ordinal()) {
                    case 0:
                        tx9Var = new tx9(str4, null);
                        exdVar = tx9Var;
                        if (exdVar != null) {
                            gt5Var.j(exdVar);
                        }
                        return woiVar;
                    case 1:
                        tx9Var = new owe(6, (Boolean) (null == true ? 1 : 0), str4);
                        exdVar = tx9Var;
                        if (exdVar != null) {
                            gt5Var.j(exdVar);
                        }
                        return woiVar;
                    case 2:
                        exdVar = new exd(beaVar.c, beaVar.d, (Integer) null, (Integer) null, 12);
                        if (exdVar != null) {
                            gt5Var.j(exdVar);
                        }
                        return woiVar;
                    case 3:
                        exdVar = new exd(beaVar.c, beaVar.d, (Integer) null, Integer.valueOf(beaVar.e), 4);
                        if (exdVar != null) {
                            gt5Var.j(exdVar);
                        }
                        return woiVar;
                    case 4:
                    case 5:
                        if (exdVar != null) {
                            gt5Var.j(exdVar);
                        }
                        return woiVar;
                    case 6:
                        tx9Var = new jfb(str4, (Integer) null, 2);
                        exdVar = tx9Var;
                        if (exdVar != null) {
                            gt5Var.j(exdVar);
                        }
                        return woiVar;
                    default:
                        qp3.c();
                        return null;
                }
            case 10:
                ka4 ka4Var = (ka4) obj;
                ka4Var.getClass();
                gt5Var.j(new sz7((String) null, ka4Var.a, ka4Var.i, 1));
                return woiVar;
            case 11:
                ne6 ne6Var = (ne6) obj;
                ne6Var.getClass();
                gt5Var.j(ne6Var);
                return woiVar;
            case 12:
                gt5Var.j(gk7.I(((Integer) obj).intValue()));
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                fc5 fc5Var = (fc5) obj;
                fc5Var.getClass();
                gt5Var.j(new bfb(fc5Var));
                return woiVar;
            case 14:
                fc5 fc5Var2 = (fc5) obj;
                fc5Var2.getClass();
                gt5Var.j(new bfb(fc5Var2));
                return woiVar;
            case 15:
                gt5Var.j(new cfb((qhb) obj));
                return woiVar;
            case 16:
                vrc vrcVar = (vrc) obj;
                vrcVar.getClass();
                gt5Var.j(vrcVar);
                return woiVar;
            case 17:
                w55 w55Var = (w55) obj;
                w55Var.getClass();
                gt5Var.j(w55Var);
                return woiVar;
            case 18:
                vrc vrcVar2 = (vrc) obj;
                vrcVar2.getClass();
                gt5Var.j(vrcVar2);
                return woiVar;
            case 19:
                w55 w55Var2 = (w55) obj;
                w55Var2.getClass();
                gt5Var.j(w55Var2);
                return woiVar;
            case 20:
                vrc vrcVar3 = (vrc) obj;
                vrcVar3.getClass();
                gt5Var.j(vrcVar3);
                return woiVar;
            case 21:
                String str5 = (String) obj;
                str5.getClass();
                gt5Var.j(new w55(str5));
                return woiVar;
            case 22:
                kt7 kt7Var = (kt7) obj;
                kt7Var.getClass();
                gt5Var.j(new sz7((String) null, kt7Var.a, kt7Var.b, 1));
                return woiVar;
            case 23:
                String str6 = (String) obj;
                str6.getClass();
                gt5Var.j(new uvf(str6));
                return woiVar;
            case 24:
                String str7 = (String) obj;
                str7.getClass();
                gt5Var.j(new wkd(str7));
                return woiVar;
            case 25:
                lv1 lv1Var = (lv1) obj;
                lv1Var.getClass();
                gt5Var.j(lv1Var);
                return woiVar;
            case 26:
                lv1 lv1Var2 = (lv1) obj;
                lv1Var2.getClass();
                gt5Var.j(lv1Var2);
                return woiVar;
            case 27:
                lv1 lv1Var3 = (lv1) obj;
                lv1Var3.getClass();
                gt5Var.j(lv1Var3);
                return woiVar;
            case 28:
                String str8 = (String) obj;
                str8.getClass();
                gt5Var.j(new q2c(str8));
                return woiVar;
            default:
                gt5Var.j(gk7.I(((Integer) obj).intValue()));
                return woiVar;
        }
    }
}
