package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class nsf {
    public static final /* synthetic */ AtomicReference a = new AtomicReference(null);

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
    public static final bzc a(Context context) {
        bzc bzcVar;
        bzc bzcVar2;
        AtomicReference atomicReference = a;
        Object obj = atomicReference.get();
        bzc bzcVar3 = obj instanceof bzc ? (bzc) obj : null;
        if (bzcVar3 != null) {
            return bzcVar3;
        }
        bzc bzcVarA = null;
        while (true) {
            Object obj2 = atomicReference.get();
            if (obj2 instanceof bzc) {
                bzcVar = (bzc) obj2;
                bzcVar2 = bzcVarA;
            } else {
                if (bzcVarA == null) {
                    Context applicationContext = context.getApplicationContext();
                    msf msfVar = obj2 instanceof msf ? (msf) obj2 : null;
                    if (msfVar != null) {
                        bzcVarA = msfVar.a(applicationContext);
                    } else {
                        msf msfVar2 = applicationContext instanceof msf ? (msf) applicationContext : null;
                        bzcVarA = msfVar2 != null ? msfVar2.a(applicationContext) : psf.a.a(applicationContext);
                    }
                }
                bzcVar = bzcVarA;
                bzcVar2 = bzcVar;
            }
            while (!atomicReference.compareAndSet(obj2, bzcVar)) {
                if (atomicReference.get() != obj2) {
                    bzcVarA = bzcVar2;
                }
            }
            return bzcVar;
        }
    }
}
