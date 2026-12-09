package defpackage;

import android.os.Build;
import android.os.StrictMode;
import android.view.View;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ns implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt t;

    public /* synthetic */ ns(gt gtVar, byte b) {
        this.q = b;
        this.t = gtVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        gt gtVar = this.t;
        switch (b) {
            case 0:
                gt.G(gtVar);
                return woi.a;
            case 1:
                pz pzVar = gtVar.k0;
                if (pzVar != null) {
                    int childCount = pzVar.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = pzVar.getChildAt(i);
                        kz kzVar = childAt instanceof kz ? (kz) childAt : null;
                        if (kzVar != null && kzVar.isLayoutRequested()) {
                            kzVar.layout(kzVar.getLeft(), kzVar.getTop(), kzVar.getRight(), kzVar.getBottom());
                        }
                    }
                }
                return woi.a;
            case 2:
                if (Build.VERSION.SDK_INT > 28 && gtVar.isAttachedToWindow()) {
                    if (gt.g1 == null) {
                        vs vsVar = new vs((byte) 0);
                        gt.g1 = vsVar;
                        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
                        try {
                            if (gt.c1 == null) {
                                gt.c1 = Class.forName("android.os.SystemProperties");
                            }
                            Method declaredMethod = gt.e1;
                            if (declaredMethod == null) {
                                StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
                                Class cls = gt.c1;
                                declaredMethod = cls != null ? cls.getDeclaredMethod("addChangeCallback", Runnable.class) : null;
                                gt.e1 = declaredMethod;
                            }
                            if (declaredMethod != null) {
                                declaredMethod.invoke(null, vsVar);
                            }
                            break;
                        } catch (Throwable unused) {
                        }
                        StrictMode.setVmPolicy(vmPolicy);
                    }
                    p3a p3aVar = gt.f1;
                    synchronized (p3aVar) {
                        if (!p3aVar.f(gtVar)) {
                            p3aVar.b(gtVar);
                        }
                        break;
                    }
                }
                return woi.a;
            default:
                Boolean bool = (Boolean) gtVar.J.getValue();
                bool.getClass();
                return bool;
        }
    }
}
