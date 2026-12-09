package defpackage;

import android.util.Log;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: loaded from: classes2.dex */
public final class kkk {
    public final String a;
    public final int b;
    public Boolean c;
    public Boolean d;
    public Long e;
    public Long f;
    public final /* synthetic */ byte g;
    public final /* synthetic */ lmk h;
    public final gok i;

    public kkk(lmk lmkVar, String str, int i, gok gokVar, byte b) {
        this.g = b;
        this.h = lmkVar;
        this.a = str;
        this.b = i;
        this.i = gokVar;
    }

    public static Boolean c(Boolean bool, boolean z) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Boolean d(String str, n3l n3lVar, k2l k2lVar) {
        List listY;
        ual.p(n3lVar);
        if (str != null && n3lVar.t() && n3lVar.B() != 1 && (n3lVar.B() != 7 ? n3lVar.u() : n3lVar.z() != 0)) {
            int iB = n3lVar.B();
            boolean zX = n3lVar.x();
            String strV = (zX || iB == 2 || iB == 7) ? n3lVar.v() : n3lVar.v().toUpperCase(Locale.ENGLISH);
            if (n3lVar.z() == 0) {
                listY = null;
            } else {
                listY = n3lVar.y();
                if (!zX) {
                    ArrayList arrayList = new ArrayList(listY.size());
                    Iterator it = listY.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((String) it.next()).toUpperCase(Locale.ENGLISH));
                    }
                    listY = Collections.unmodifiableList(arrayList);
                }
            }
            String str2 = iB == 2 ? strV : null;
            if (iB != 7 ? strV != null : !(listY == null || listY.isEmpty())) {
                if (!zX && iB != 2) {
                    str = str.toUpperCase(Locale.ENGLISH);
                }
                switch (iB - 1) {
                    case 1:
                        if (str2 != null) {
                            try {
                                return Boolean.valueOf(Pattern.compile(str2, true != zX ? 66 : 0).matcher(str).matches());
                            } catch (PatternSyntaxException unused) {
                                if (k2lVar != null) {
                                    k2lVar.A.b("Invalid regular expression in REGEXP audience filter. expression", str2);
                                }
                            }
                        }
                        break;
                    case 2:
                        return Boolean.valueOf(str.startsWith(strV));
                    case 3:
                        return Boolean.valueOf(str.endsWith(strV));
                    case 4:
                        return Boolean.valueOf(str.contains(strV));
                    case 5:
                        return Boolean.valueOf(str.equals(strV));
                    case 6:
                        if (listY != null) {
                            return Boolean.valueOf(listY.contains(str));
                        }
                        break;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0080  */
    /* JADX WARN: Code duplicated, block: B:35:0x0083  */
    /* JADX WARN: Code duplicated, block: B:37:0x0086  */
    /* JADX WARN: Code duplicated, block: B:39:0x0089 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:42:0x0091  */
    /* JADX WARN: Code duplicated, block: B:44:0x0097  */
    /* JADX WARN: Code duplicated, block: B:47:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x009f  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00db  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00fd  */
    public static Boolean e(BigDecimal bigDecimal, f3l f3lVar, double d) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        int i;
        ual.p(f3lVar);
        if (f3lVar.t()) {
            if (f3lVar.D() != 1 && (f3lVar.D() != 5 ? f3lVar.w() : !(!f3lVar.y() || !f3lVar.A()))) {
                int iD = f3lVar.D();
                try {
                    if (f3lVar.D() == 5) {
                        if (ybl.E0(f3lVar.z()) && ybl.E0(f3lVar.B())) {
                            BigDecimal bigDecimal5 = new BigDecimal(f3lVar.z());
                            bigDecimal4 = new BigDecimal(f3lVar.B());
                            bigDecimal3 = bigDecimal5;
                            bigDecimal2 = null;
                            if (iD == 5 ? bigDecimal2 != null : bigDecimal3 != null) {
                                i = iD - 1;
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            if (i == 4 && bigDecimal3 != null) {
                                                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal3) < 0 && bigDecimal.compareTo(bigDecimal4) <= 0);
                                            }
                                        } else if (bigDecimal2 != null) {
                                            if (d != 0.0d) {
                                                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d).multiply(new BigDecimal(2)))) <= 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d).multiply(new BigDecimal(2)))) < 0);
                                            }
                                            return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
                                        }
                                    } else if (bigDecimal2 != null) {
                                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                                    }
                                } else if (bigDecimal2 != null) {
                                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                                }
                            }
                        }
                    } else if (ybl.E0(f3lVar.x())) {
                        bigDecimal2 = new BigDecimal(f3lVar.x());
                        bigDecimal3 = null;
                        bigDecimal4 = null;
                        if (iD == 5) {
                            i = iD - 1;
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        if (i == 4) {
                                            return Boolean.valueOf(bigDecimal.compareTo(bigDecimal3) < 0 && bigDecimal.compareTo(bigDecimal4) <= 0);
                                        }
                                    } else if (bigDecimal2 != null) {
                                        if (d != 0.0d) {
                                            return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d).multiply(new BigDecimal(2)))) <= 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d).multiply(new BigDecimal(2)))) < 0);
                                        }
                                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
                                    }
                                } else if (bigDecimal2 != null) {
                                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                                }
                            } else if (bigDecimal2 != null) {
                                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                            }
                        } else {
                            i = iD - 1;
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        if (i == 4) {
                                            return Boolean.valueOf(bigDecimal.compareTo(bigDecimal3) < 0 && bigDecimal.compareTo(bigDecimal4) <= 0);
                                        }
                                    } else if (bigDecimal2 != null) {
                                        if (d != 0.0d) {
                                            return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d).multiply(new BigDecimal(2)))) <= 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d).multiply(new BigDecimal(2)))) < 0);
                                        }
                                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
                                    }
                                } else if (bigDecimal2 != null) {
                                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                                }
                            } else if (bigDecimal2 != null) {
                                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                            }
                        }
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0294  */
    /* JADX WARN: Code duplicated, block: B:109:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:117:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:123:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:128:0x0300  */
    /* JADX WARN: Code duplicated, block: B:130:0x0306  */
    /* JADX WARN: Code duplicated, block: B:131:0x0318  */
    /* JADX WARN: Code duplicated, block: B:133:0x031e  */
    /* JADX WARN: Code duplicated, block: B:135:0x0326  */
    /* JADX WARN: Code duplicated, block: B:137:0x0330  */
    /* JADX WARN: Code duplicated, block: B:143:0x0348  */
    /* JADX WARN: Code duplicated, block: B:146:0x0351  */
    /* JADX WARN: Code duplicated, block: B:151:0x0387 A[EDGE_INSN: B:151:0x0387->B:154:0x03b1 BREAK  A[LOOP:1: B:58:0x0184->B:63:0x01a7]] */
    /* JADX WARN: Code duplicated, block: B:152:0x039a A[EDGE_INSN: B:152:0x039a->B:154:0x03b1 BREAK  A[LOOP:1: B:58:0x0184->B:63:0x01a7]] */
    /* JADX WARN: Code duplicated, block: B:193:0x0337 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x01af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x019a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x0239 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x01f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x01d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x0211 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x01f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x0223 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x01bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x0266 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x02b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x0282 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x0171 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x02b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x03ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x027c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x02fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:0x02c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:0x0171 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x02f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x036c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x0357 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x03b1 A[EDGE_INSN: B:227:0x03b1->B:154:0x03b1 BREAK  A[LOOP:1: B:58:0x0184->B:63:0x01a7], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:0x034e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x02bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:0x0381 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x0241 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x0241 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0177  */
    /* JADX WARN: Code duplicated, block: B:60:0x018a  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a7 A[LOOP:1: B:58:0x0184->B:63:0x01a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:73:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:80:0x0202  */
    /* JADX WARN: Code duplicated, block: B:81:0x020b  */
    /* JADX WARN: Code duplicated, block: B:85:0x0217  */
    /* JADX WARN: Code duplicated, block: B:90:0x0247  */
    /* JADX WARN: Code duplicated, block: B:95:0x025b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0274  */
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
    public final boolean a(Long l, Long l2, n6l n6lVar, long j, tsk tskVar, boolean z) {
        HashSet hashSet;
        Iterator it;
        ve0 ve0Var;
        Iterator it2;
        Iterator it3;
        boolean z2;
        k2l k2lVar;
        a3l a3lVar;
        boolean z3;
        String strA;
        Object obj;
        Boolean boolE;
        Boolean boolE2;
        String str;
        f3l f3lVarW;
        Boolean boolE3;
        v6l v6lVar;
        Long lValueOf;
        Double dValueOf;
        a3l a3lVar2;
        Boolean boolE4;
        int i;
        wqk.a();
        lmk lmkVar = this.h;
        f4l f4lVar = (f4l) lmkVar.q;
        zrk zrkVar = f4lVar.v;
        k2l k2lVar2 = f4lVar.x;
        r1l r1lVar = f4lVar.B;
        x0l x0lVar = z0l.C0;
        String str2 = this.a;
        boolean zJ0 = zrkVar.j0(str2, x0lVar);
        v2l v2lVar = (v2l) this.i;
        long j2 = v2lVar.E() ? tskVar.e : j;
        f4l.m(k2lVar2);
        h2l h2lVar = k2lVar2.F;
        h2l h2lVar2 = k2lVar2.A;
        boolean zIsLoggable = Log.isLoggable(k2lVar2.f0(), 2);
        int i2 = this.b;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        Boolean bool = null;
        if (zIsLoggable) {
            f4l.m(k2lVar2);
            h2lVar.d("Evaluating filter. audience, filter, event", Integer.valueOf(i2), v2lVar.t() ? Integer.valueOf(v2lVar.u()) : null, r1lVar.a(v2lVar.v()));
            f4l.m(k2lVar2);
            ybl yblVar = lmkVar.t.y;
            sbl.W(yblVar);
            StringBuilder sb = new StringBuilder();
            sb.append("\nevent_filter {\n");
            if (v2lVar.t()) {
                i = 0;
                ybl.v0(sb, 0, "filter_id", Integer.valueOf(v2lVar.u()));
            } else {
                i = 0;
            }
            ybl.v0(sb, i, "event_name", ((f4l) yblVar.q).B.a(v2lVar.v()));
            String strS0 = ybl.s0(v2lVar.B(), v2lVar.C(), v2lVar.E());
            if (!strS0.isEmpty()) {
                ybl.v0(sb, 0, "filter_type", strS0);
            }
            if (v2lVar.z()) {
                ybl.w0(sb, 1, "event_count_filter", v2lVar.A());
            }
            if (v2lVar.x() > 0) {
                sb.append("  filters {\n");
                Iterator it4 = v2lVar.w().iterator();
                while (it4.hasNext()) {
                    yblVar.q0(sb, 2, (a3l) it4.next());
                }
            }
            ybl.r0(1, sb);
            sb.append("}\n}\n");
            h2lVar.b("Filter definition", sb.toString());
        }
        if (!v2lVar.t() || v2lVar.u() > 256) {
            f4l.m(k2lVar2);
            h2lVar2.c(k2l.d0(str2), String.valueOf(v2lVar.t() ? Integer.valueOf(v2lVar.u()) : null), "Invalid event filter ID. appId, id");
            return false;
        }
        boolean z4 = v2lVar.B() || v2lVar.C() || v2lVar.E();
        if (z && !z4) {
            f4l.m(k2lVar2);
            h2lVar.c(Integer.valueOf(i2), v2lVar.t() ? Integer.valueOf(v2lVar.u()) : null, "Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID");
            return true;
        }
        String strY = n6lVar.y();
        if (!v2lVar.z()) {
            hashSet = new HashSet();
            it = v2lVar.w().iterator();
            while (true) {
                if (it.hasNext()) {
                    ve0Var = new ve0(0);
                    it2 = n6lVar.v().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            it3 = v2lVar.w().iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    z2 = zJ0;
                                    k2lVar = k2lVar2;
                                    bool = Boolean.TRUE;
                                    break;
                                }
                                a3lVar = (a3l) it3.next();
                                if (a3lVar.x()) {
                                    z3 = false;
                                } else {
                                    z3 = false;
                                }
                                strA = a3lVar.A();
                                if (strA.isEmpty()) {
                                    obj = ve0Var.get(strA);
                                    if (obj instanceof Long) {
                                        if (obj instanceof Double) {
                                            if (obj instanceof String) {
                                                z2 = zJ0;
                                                k2lVar = k2lVar2;
                                                if (obj == null) {
                                                    f4l.m(k2lVar);
                                                    h2lVar2.c(r1lVar.a(strY), r1lVar.b(strA), "Unknown param type. event, param");
                                                    break;
                                                }
                                                f4l.m(k2lVar);
                                                h2lVar.c(r1lVar.a(strY), r1lVar.b(strA), "Missing param for filter. event, param");
                                                bool = Boolean.FALSE;
                                                break;
                                            }
                                            if (a3lVar.t()) {
                                                if (a3lVar.v()) {
                                                    z2 = zJ0;
                                                    k2lVar = k2lVar2;
                                                    f4l.m(k2lVar);
                                                    h2lVar2.c(r1lVar.a(strY), r1lVar.b(strA), "No filter for String param. event, param");
                                                    break;
                                                }
                                                str = (String) obj;
                                                if (ybl.E0(str)) {
                                                    z2 = zJ0;
                                                    k2lVar = k2lVar2;
                                                    f4l.m(k2lVar);
                                                    h2lVar2.c(r1lVar.a(strY), r1lVar.b(strA), "Invalid param value for number filter. event, param");
                                                    break;
                                                }
                                                f3lVarW = a3lVar.w();
                                                if (ybl.E0(str)) {
                                                    z2 = zJ0;
                                                    k2lVar = k2lVar2;
                                                    boolE3 = e(new BigDecimal(str), f3lVarW, 0.0d);
                                                } else {
                                                    z2 = zJ0;
                                                    k2lVar = k2lVar2;
                                                    boolE3 = null;
                                                }
                                            } else {
                                                n3l n3lVarU = a3lVar.u();
                                                f4l.m(k2lVar2);
                                                boolE3 = d((String) obj, n3lVarU, k2lVar2);
                                                z2 = zJ0;
                                                k2lVar = k2lVar2;
                                            }
                                            if (boolE3 == null) {
                                                break;
                                                break;
                                            }
                                            if (boolE3.booleanValue() == z3) {
                                                bool = Boolean.FALSE;
                                                break;
                                            }
                                            k2lVar2 = k2lVar;
                                            zJ0 = z2;
                                        } else if (a3lVar.v()) {
                                            double dDoubleValue = ((Double) obj).doubleValue();
                                            boolE2 = e(new BigDecimal(dDoubleValue), a3lVar.w(), Math.ulp(dDoubleValue));
                                            if (boolE2 != null) {
                                                if (boolE2.booleanValue() == z3) {
                                                    bool = Boolean.FALSE;
                                                }
                                            }
                                        } else {
                                            f4l.m(k2lVar2);
                                            h2lVar2.c(r1lVar.a(strY), r1lVar.b(strA), "No number filter for double param. event, param");
                                        }
                                    } else if (a3lVar.v()) {
                                        boolE = e(new BigDecimal(((Long) obj).longValue()), a3lVar.w(), 0.0d);
                                        if (boolE == null) {
                                            if (boolE.booleanValue() == z3) {
                                                bool = Boolean.FALSE;
                                            }
                                        }
                                    } else {
                                        f4l.m(k2lVar2);
                                        h2lVar2.c(r1lVar.a(strY), r1lVar.b(strA), "No number filter for long param. event, param");
                                    }
                                } else {
                                    f4l.m(k2lVar2);
                                    h2lVar2.b("Event has empty param name. event", r1lVar.a(strY));
                                }
                            }
                        } else {
                            v6lVar = (v6l) it2.next();
                            if (!hashSet.contains(v6lVar.u())) {
                                if (v6lVar.x()) {
                                    String strU = v6lVar.u();
                                    if (v6lVar.x()) {
                                        lValueOf = Long.valueOf(v6lVar.y());
                                    } else {
                                        lValueOf = null;
                                    }
                                    ve0Var.put(strU, lValueOf);
                                } else if (v6lVar.B()) {
                                    String strU2 = v6lVar.u();
                                    if (v6lVar.B()) {
                                        dValueOf = Double.valueOf(v6lVar.C());
                                    } else {
                                        dValueOf = null;
                                    }
                                    ve0Var.put(strU2, dValueOf);
                                } else if (v6lVar.v()) {
                                    ve0Var.put(v6lVar.u(), v6lVar.w());
                                } else {
                                    f4l.m(k2lVar2);
                                    h2lVar2.c(r1lVar.a(strY), r1lVar.b(v6lVar.u()), "Unknown value for param. event, param");
                                }
                            }
                        }
                    }
                } else {
                    a3lVar2 = (a3l) it.next();
                    if (a3lVar2.A().isEmpty()) {
                        f4l.m(k2lVar2);
                        h2lVar2.b("null or empty param name in filter. event", r1lVar.a(strY));
                    } else {
                        hashSet.add(a3lVar2.A());
                    }
                }
                z2 = zJ0;
                k2lVar = k2lVar2;
                break;
            }
        }
        try {
            boolE4 = e(new BigDecimal(j2), v2lVar.A(), 0.0d);
        } catch (NumberFormatException unused) {
            boolE4 = null;
        }
        if (boolE4 != null) {
            if (boolE4.booleanValue()) {
                hashSet = new HashSet();
                it = v2lVar.w().iterator();
                while (true) {
                    if (it.hasNext()) {
                        ve0Var = new ve0(0);
                        it2 = n6lVar.v().iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                it3 = v2lVar.w().iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        z2 = zJ0;
                                        k2lVar = k2lVar2;
                                        bool = Boolean.TRUE;
                                        break;
                                    }
                                    a3lVar = (a3l) it3.next();
                                    if (a3lVar.x() || !a3lVar.y()) {
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                    }
                                    strA = a3lVar.A();
                                    if (strA.isEmpty()) {
                                        obj = ve0Var.get(strA);
                                        if (obj instanceof Long) {
                                            if (obj instanceof Double) {
                                                if (obj instanceof String) {
                                                    z2 = zJ0;
                                                    k2lVar = k2lVar2;
                                                    if (obj == null) {
                                                        f4l.m(k2lVar);
                                                        h2lVar2.c(r1lVar.a(strY), r1lVar.b(strA), "Unknown param type. event, param");
                                                        break;
                                                    }
                                                    f4l.m(k2lVar);
                                                    h2lVar.c(r1lVar.a(strY), r1lVar.b(strA), "Missing param for filter. event, param");
                                                    bool = Boolean.FALSE;
                                                    break;
                                                }
                                                if (a3lVar.t()) {
                                                    if (a3lVar.v()) {
                                                        z2 = zJ0;
                                                        k2lVar = k2lVar2;
                                                        f4l.m(k2lVar);
                                                        h2lVar2.c(r1lVar.a(strY), r1lVar.b(strA), "No filter for String param. event, param");
                                                        break;
                                                    }
                                                    str = (String) obj;
                                                    if (ybl.E0(str)) {
                                                        z2 = zJ0;
                                                        k2lVar = k2lVar2;
                                                        f4l.m(k2lVar);
                                                        h2lVar2.c(r1lVar.a(strY), r1lVar.b(strA), "Invalid param value for number filter. event, param");
                                                        break;
                                                    }
                                                    f3lVarW = a3lVar.w();
                                                    if (ybl.E0(str)) {
                                                        z2 = zJ0;
                                                        k2lVar = k2lVar2;
                                                        boolE3 = null;
                                                    } else {
                                                        try {
                                                            z2 = zJ0;
                                                            k2lVar = k2lVar2;
                                                            try {
                                                                boolE3 = e(new BigDecimal(str), f3lVarW, 0.0d);
                                                            } catch (NumberFormatException unused2) {
                                                                boolE3 = null;
                                                            }
                                                        } catch (NumberFormatException unused3) {
                                                            z2 = zJ0;
                                                            k2lVar = k2lVar2;
                                                        }
                                                    }
                                                } else {
                                                    n3l n3lVarU2 = a3lVar.u();
                                                    f4l.m(k2lVar2);
                                                    boolE3 = d((String) obj, n3lVarU2, k2lVar2);
                                                    z2 = zJ0;
                                                    k2lVar = k2lVar2;
                                                }
                                                if (boolE3 == null) {
                                                    break;
                                                }
                                                if (boolE3.booleanValue() == z3) {
                                                    bool = Boolean.FALSE;
                                                    break;
                                                }
                                                k2lVar2 = k2lVar;
                                                zJ0 = z2;
                                            } else if (a3lVar.v()) {
                                                f4l.m(k2lVar2);
                                                h2lVar2.c(r1lVar.a(strY), r1lVar.b(strA), "No number filter for double param. event, param");
                                            } else {
                                                double dDoubleValue2 = ((Double) obj).doubleValue();
                                                try {
                                                    boolE2 = e(new BigDecimal(dDoubleValue2), a3lVar.w(), Math.ulp(dDoubleValue2));
                                                } catch (NumberFormatException unused4) {
                                                    boolE2 = null;
                                                }
                                                if (boolE2 != null) {
                                                    if (boolE2.booleanValue() == z3) {
                                                        bool = Boolean.FALSE;
                                                    }
                                                }
                                            }
                                        } else if (a3lVar.v()) {
                                            f4l.m(k2lVar2);
                                            h2lVar2.c(r1lVar.a(strY), r1lVar.b(strA), "No number filter for long param. event, param");
                                        } else {
                                            try {
                                                boolE = e(new BigDecimal(((Long) obj).longValue()), a3lVar.w(), 0.0d);
                                            } catch (NumberFormatException unused5) {
                                                boolE = null;
                                            }
                                            if (boolE == null) {
                                                if (boolE.booleanValue() == z3) {
                                                    bool = Boolean.FALSE;
                                                }
                                            }
                                        }
                                    } else {
                                        f4l.m(k2lVar2);
                                        h2lVar2.b("Event has empty param name. event", r1lVar.a(strY));
                                    }
                                }
                            } else {
                                v6lVar = (v6l) it2.next();
                                if (!hashSet.contains(v6lVar.u())) {
                                    if (v6lVar.x()) {
                                        String strU3 = v6lVar.u();
                                        if (v6lVar.x()) {
                                            lValueOf = Long.valueOf(v6lVar.y());
                                        } else {
                                            lValueOf = null;
                                        }
                                        ve0Var.put(strU3, lValueOf);
                                    } else if (v6lVar.B()) {
                                        String strU4 = v6lVar.u();
                                        if (v6lVar.B()) {
                                            dValueOf = Double.valueOf(v6lVar.C());
                                        } else {
                                            dValueOf = null;
                                        }
                                        ve0Var.put(strU4, dValueOf);
                                    } else if (v6lVar.v()) {
                                        ve0Var.put(v6lVar.u(), v6lVar.w());
                                    } else {
                                        f4l.m(k2lVar2);
                                        h2lVar2.c(r1lVar.a(strY), r1lVar.b(v6lVar.u()), "Unknown value for param. event, param");
                                    }
                                }
                            }
                        }
                    } else {
                        a3lVar2 = (a3l) it.next();
                        if (a3lVar2.A().isEmpty()) {
                            f4l.m(k2lVar2);
                            h2lVar2.b("null or empty param name in filter. event", r1lVar.a(strY));
                        } else {
                            hashSet.add(a3lVar2.A());
                        }
                    }
                }
            } else {
                bool = Boolean.FALSE;
            }
        }
        z2 = zJ0;
        k2lVar = k2lVar2;
        break;
        f4l.m(k2lVar);
        h2lVar.b("Event filter result", bool == null ? "null" : bool);
        if (bool == null) {
            return false;
        }
        Boolean bool2 = Boolean.TRUE;
        this.c = bool2;
        if (!bool.booleanValue()) {
            return true;
        }
        this.d = bool2;
        if (!z4 || !n6lVar.z()) {
            return true;
        }
        Long lValueOf2 = Long.valueOf(n6lVar.A());
        if (v2lVar.C()) {
            if (z2 && v2lVar.z()) {
                lValueOf2 = l;
            }
            this.f = lValueOf2;
            return true;
        }
        if (z2 && v2lVar.z()) {
            lValueOf2 = l2;
        }
        this.e = lValueOf2;
        return true;
    }

    public final boolean b(Long l, Long l2, e8l e8lVar, boolean z) {
        boolean z2;
        Boolean boolC;
        Boolean boolE;
        Boolean boolE2;
        Boolean boolE3;
        wqk.a();
        f4l f4lVar = (f4l) this.h.q;
        zrk zrkVar = f4lVar.v;
        r1l r1lVar = f4lVar.B;
        k2l k2lVar = f4lVar.x;
        boolean zJ0 = zrkVar.j0(this.a, z0l.A0);
        i3l i3lVar = (i3l) this.i;
        boolean zX = i3lVar.x();
        boolean zY = i3lVar.y();
        boolean zA = i3lVar.A();
        boolean z3 = zX || zY || zA;
        if (z && !z3) {
            f4l.m(k2lVar);
            k2lVar.F.c(Integer.valueOf(this.b), i3lVar.t() ? Integer.valueOf(i3lVar.u()) : null, "Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID");
            return true;
        }
        a3l a3lVarW = i3lVar.w();
        boolean zY2 = a3lVarW.y();
        if (!e8lVar.y()) {
            z2 = zA;
            if (!e8lVar.A()) {
                if (!e8lVar.w()) {
                    f4l.m(k2lVar);
                    k2lVar.A.b("User property has no value, property", r1lVar.c(e8lVar.v()));
                } else if (a3lVarW.t()) {
                    String strX = e8lVar.x();
                    n3l n3lVarU = a3lVarW.u();
                    f4l.m(k2lVar);
                    boolC = c(d(strX, n3lVarU, k2lVar), zY2);
                } else if (!a3lVarW.v()) {
                    f4l.m(k2lVar);
                    k2lVar.A.b("No string or number filter defined. property", r1lVar.c(e8lVar.v()));
                } else if (ybl.E0(e8lVar.x())) {
                    String strX2 = e8lVar.x();
                    f3l f3lVarW = a3lVarW.w();
                    if (ybl.E0(strX2)) {
                        try {
                            boolE = e(new BigDecimal(strX2), f3lVarW, 0.0d);
                        } catch (NumberFormatException unused) {
                            boolE = null;
                        }
                    } else {
                        boolE = null;
                    }
                    boolC = c(boolE, zY2);
                } else {
                    f4l.m(k2lVar);
                    k2lVar.A.c(r1lVar.c(e8lVar.v()), e8lVar.x(), "Invalid user property value for Numeric number filter. property, value");
                }
                boolC = null;
            } else if (a3lVarW.v()) {
                double dB = e8lVar.B();
                try {
                    boolE2 = e(new BigDecimal(dB), a3lVarW.w(), Math.ulp(dB));
                } catch (NumberFormatException unused2) {
                    boolE2 = null;
                }
                boolC = c(boolE2, zY2);
            } else {
                f4l.m(k2lVar);
                k2lVar.A.b("No number filter for double property. property", r1lVar.c(e8lVar.v()));
                boolC = null;
            }
        } else if (a3lVarW.v()) {
            z2 = zA;
            try {
                boolE3 = e(new BigDecimal(e8lVar.z()), a3lVarW.w(), 0.0d);
            } catch (NumberFormatException unused3) {
                boolE3 = null;
            }
            boolC = c(boolE3, zY2);
        } else {
            f4l.m(k2lVar);
            k2lVar.A.b("No number filter for long property. property", r1lVar.c(e8lVar.v()));
            z2 = zA;
            boolC = null;
        }
        f4l.m(k2lVar);
        k2lVar.F.b("Property filter result", boolC == null ? "null" : boolC);
        if (boolC == null) {
            return false;
        }
        this.c = Boolean.TRUE;
        if (!z2 || boolC.booleanValue()) {
            if (!z || i3lVar.x()) {
                this.d = boolC;
            }
            if (boolC.booleanValue() && z3 && e8lVar.t()) {
                long jU = e8lVar.u();
                if (l != null) {
                    jU = l.longValue();
                }
                if (zJ0 && i3lVar.x() && !i3lVar.y() && l2 != null) {
                    jU = l2.longValue();
                }
                if (i3lVar.y()) {
                    this.f = Long.valueOf(jU);
                } else {
                    this.e = Long.valueOf(jU);
                }
            }
        }
        return true;
    }
}
