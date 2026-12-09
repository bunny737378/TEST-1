package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes.dex */
public final class ro3 extends ojg implements gt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte w = 1;
    public byte x;
    public Object y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ro3(mp3 mp3Var, xk9 xk9Var, ja3 ja3Var) {
        super(1, ja3Var);
        this.z = mp3Var;
        this.A = xk9Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((ro3) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        Object obj = this.A;
        switch (b) {
            case 0:
                return new ro3((mp3) this.z, (xk9) obj, ja3Var);
            default:
                return new ro3((eb5) obj, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:75:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:76:0x00fb  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v5, types: [byte] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.io.Closeable] */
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
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        mfc mfcVar;
        xk9 xk9Var;
        sv2 sv2Var;
        sv2 sv2Var2;
        yb3 yb3Var;
        Throwable thA;
        boolean zG0;
        FileInputStream fileInputStream;
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        Object obj2 = this.A;
        switch (b) {
            case 0:
                mp3 mp3Var = (mp3) this.z;
                byte b2 = this.x;
                try {
                    try {
                        if (b2 != 0) {
                            if (b2 != 1) {
                                if (b2 != 2) {
                                    ds.r("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                sv2Var2 = (sv2) this.y;
                                try {
                                    d26.N(obj);
                                } catch (Throwable th) {
                                    th = th;
                                    obj = new acd(th);
                                }
                                break;
                            } else {
                                d26.N(obj);
                            }
                            thA = dcd.a(obj);
                            if (thA == null) {
                                zG0 = sv2Var2.g0(obj);
                            } else {
                                sv2Var2.getClass();
                                zG0 = sv2Var2.g0(new vv2(thA, false));
                            }
                            return Boolean.valueOf(zG0);
                        }
                        d26.N(obj);
                        this.x = (byte) 1;
                        obj = null;
                        yb3 yb3Var2 = this.t;
                        yb3Var2.getClass();
                        yb3 yb3VarO = yb3Var.O(yb3Var2);
                        sb2 sb2Var = new sb2(mp3Var, xk9Var, mfcVar, (ja3) null);
                        this.y = sv2Var;
                        this.x = (byte) 2;
                        obj = i53.T(yb3VarO, sb2Var, this);
                        if (obj == jc3Var) {
                            return jc3Var;
                        }
                        sv2Var2 = sv2Var;
                        thA = dcd.a(obj);
                        if (thA == null) {
                            zG0 = sv2Var2.g0(obj);
                        } else {
                            sv2Var2.getClass();
                            zG0 = sv2Var2.g0(new vv2(thA, false));
                        }
                        return Boolean.valueOf(zG0);
                    } catch (Throwable th2) {
                        th = th2;
                        sv2Var2 = sv2Var;
                        obj = new acd(th);
                    }
                    yb3Var = xk9Var.d;
                } catch (Throwable th3) {
                    th = th3;
                }
                mfcVar = (mfc) obj;
                xk9Var = (xk9) obj2;
                sv2Var = xk9Var.b;
                break;
            default:
                eb5 eb5Var = (eb5) obj2;
                ?? r0 = this.x;
                try {
                    try {
                        try {
                            if (r0 == 0) {
                                d26.N(obj);
                                FileInputStream fileInputStream2 = new FileInputStream(eb5Var.a);
                                q9e q9eVar = eb5Var.b;
                                this.y = fileInputStream2;
                                this.z = null;
                                this.x = (byte) 1;
                                obj = q9eVar.h(fileInputStream2);
                                r0 = fileInputStream2;
                                if (obj == jc3Var) {
                                    return jc3Var;
                                }
                            } else {
                                if (r0 != 1) {
                                    if (r0 != 2) {
                                        ds.r("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    fileInputStream = (FileInputStream) this.z;
                                    try {
                                        d26.N(obj);
                                        nal.g(fileInputStream, null);
                                        return obj;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        try {
                                            throw th;
                                        } catch (Throwable th5) {
                                            nal.g(fileInputStream, th);
                                            throw th5;
                                        }
                                    }
                                }
                                FileInputStream fileInputStream3 = (FileInputStream) this.y;
                                d26.N(obj);
                                r0 = fileInputStream3;
                            }
                            nal.g(r0, null);
                            break;
                        } catch (Throwable th6) {
                            try {
                                throw th6;
                            } catch (Throwable th7) {
                                nal.g(r0, th6);
                                throw th7;
                            }
                        }
                    } catch (FileNotFoundException unused) {
                        File file = eb5Var.a;
                        q9e q9eVar2 = eb5Var.b;
                        if (!file.exists()) {
                            return q9eVar2.d();
                        }
                        FileInputStream fileInputStream4 = new FileInputStream(eb5Var.a);
                        try {
                            this.y = null;
                            this.z = fileInputStream4;
                            this.x = (byte) 2;
                            Object objH = q9eVar2.h(fileInputStream4);
                            if (objH == jc3Var) {
                                return jc3Var;
                            }
                            fileInputStream = fileInputStream4;
                            obj = objH;
                        } catch (Throwable th8) {
                            th = th8;
                            fileInputStream = fileInputStream4;
                            throw th;
                        }
                    }
                    return obj;
                } catch (Exception e) {
                    if (e instanceof FileNotFoundException) {
                        throw cz1.A0(eb5Var.a.getParent(), (FileNotFoundException) e);
                    }
                    throw e;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ro3(eb5 eb5Var, ja3 ja3Var) {
        super(1, ja3Var);
        this.A = eb5Var;
    }
}
