package defpackage;

import android.os.Build;
import android.view.View;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class sak extends p42 implements Runnable, una, View.OnAttachStateChangeListener {
    public static final Integer[] B = {8, 64, 4, 1, 128, 16, 2, 32};
    public final a3a A;
    public final gt u;
    public boolean v;
    public int w;
    public hak x;
    public final f4b y;
    public final a3a z;

    public sak(gt gtVar) {
        super(1);
        this.u = gtVar;
        this.y = tl8.B(null);
        this.z = new a3a(8);
        this.A = new a3a(8);
    }

    @Override // defpackage.p42
    public final void a(n9k n9kVar) {
        boolean z = false;
        this.v = false;
        int iC = n9kVar.a.c();
        h(iC).setValue(null);
        i(iC).setValue(null);
        this.w &= ~iC;
        this.x = null;
        synchronized (xyf.d) {
            z3a z3aVar = xyf.k.h;
            if (z3aVar != null && z3aVar.h()) {
                z = true;
            }
        }
        if (z) {
            xyf.c();
        }
    }

    @Override // defpackage.p42
    public final void b(n9k n9kVar) {
        this.v = true;
    }

    @Override // defpackage.p42
    public final hak c(hak hakVar, List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            n9k n9kVar = (n9k) list.get(i);
            int iC = n9kVar.a.c();
            if ((this.w & iC) != 0) {
                h(iC).setValue(n9kVar);
            }
        }
        k(hakVar);
        return hakVar;
    }

    @Override // defpackage.p42
    public final j27 d(n9k n9kVar, j27 j27Var) {
        hak hakVar = this.x;
        boolean z = false;
        this.v = false;
        this.x = null;
        if (n9kVar.a.a() != 0 && hakVar != null) {
            int iC = n9kVar.a.c();
            hak hakVarG = g();
            u27 u27VarI = hakVarG != null ? hakVarG.a.i(iC) : null;
            u27 u27VarI2 = hakVar.a.i(iC);
            if (!e77.i(u27VarI2, u27VarI) && u27VarI != null) {
                this.w |= iC;
                h(iC).setValue(n9kVar);
                i(iC).setValue(new rak(u27VarI, u27VarI2));
                synchronized (xyf.d) {
                    z3a z3aVar = xyf.k.h;
                    if (z3aVar != null && z3aVar.h()) {
                        z = true;
                    }
                }
                if (z) {
                    xyf.c();
                    return j27Var;
                }
            }
        }
        return j27Var;
    }

    public final hak g() {
        return (hak) this.y.getValue();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final e4a h(int i) {
        a3a a3aVar = this.z;
        e4a e4aVar = (e4a) a3aVar.b(i);
        if (e4aVar != null) {
            return e4aVar;
        }
        f4b f4bVarB = tl8.B(null);
        a3aVar.j(i, f4bVarB);
        return f4bVarB;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final e4a i(int i) {
        a3a a3aVar = this.A;
        e4a e4aVar = (e4a) a3aVar.b(i);
        if (e4aVar != null) {
            return e4aVar;
        }
        f4b f4bVarB = tl8.B(null);
        a3aVar.j(i, f4bVarB);
        return f4bVarB;
    }

    @Override // defpackage.una
    public final hak j(View view, hak hakVar) {
        if (this.v) {
            this.x = hakVar;
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
                return hakVar;
            }
        } else if (this.w == 0) {
            k(hakVar);
        }
        return hakVar;
    }

    public final void k(hak hakVar) {
        this.u.get_uiMediaScope$androidx_compose_ui_ui();
        boolean z = false;
        if (g() == null) {
            u27 u27Var = u27.e;
            Integer[] numArr = B;
            int i = 0;
            while (true) {
                if (i >= 8) {
                    bd4 bd4VarH = hakVar.a.h();
                    if (bd4VarH != null) {
                        if (!bd4VarH.a().equals(u27.e)) {
                            break;
                        }
                        if (!(Build.VERSION.SDK_INT >= 28 ? n50.e(bd4VarH.a) : Collections.EMPTY_LIST).isEmpty()) {
                            break;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                int iIntValue = numArr[i].intValue();
                if (!e77.i(iIntValue == 8 ? hakVar.a.i(iIntValue) : hakVar.a.j(iIntValue), u27Var)) {
                    break;
                } else {
                    i++;
                }
            }
        }
        this.y.setValue(hakVar);
        synchronized (xyf.d) {
            z3a z3aVar = xyf.k.h;
            if (z3aVar != null && z3aVar.h()) {
                z = true;
            }
        }
        if (z) {
            xyf.c();
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        WeakHashMap weakHashMap = dzi.a;
        wyi.c(view, this);
        n9k.a(view, this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        WeakHashMap weakHashMap = dzi.a;
        wyi.c(view, null);
        n9k.a(view, null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.v) {
            this.w = 0;
            this.v = false;
            hak hakVar = this.x;
            if (hakVar != null) {
                k(hakVar);
                this.x = null;
            }
        }
    }
}
