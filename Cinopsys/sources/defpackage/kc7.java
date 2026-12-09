package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public class kc7 extends f2 {
    public final /* synthetic */ byte g;
    public final Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc7(ha7 ha7Var, gt5 gt5Var, byte b) {
        super(ha7Var, gt5Var);
        this.g = b;
        ha7Var.getClass();
        switch (b) {
            case 1:
                super(ha7Var, gt5Var);
                this.h = new ArrayList();
                break;
            default:
                this.h = new LinkedHashMap();
                break;
        }
    }

    @Override // defpackage.f2
    public final String F(i9e i9eVar, int i) {
        switch (this.g) {
            case 1:
                i9eVar.getClass();
                return String.valueOf(i);
            default:
                return super.F(i9eVar, i);
        }
    }

    @Override // defpackage.f2
    public wa7 J() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                return new pb7((LinkedHashMap) obj);
            default:
                return new ja7((ArrayList) obj);
        }
    }

    @Override // defpackage.f2
    public void M(wa7 wa7Var, String str) {
        byte b = this.g;
        Object obj = this.h;
        str.getClass();
        wa7Var.getClass();
        switch (b) {
            case 0:
                ((LinkedHashMap) obj).put(str, wa7Var);
                break;
            default:
                ((ArrayList) obj).add(Integer.parseInt(str), wa7Var);
                break;
        }
    }

    @Override // defpackage.f2, defpackage.i13
    public final void z(i9e i9eVar, int i, id7 id7Var, Object obj) {
        switch (this.g) {
            case 0:
                i9eVar.getClass();
                id7Var.getClass();
                if (obj != null || this.d.c) {
                    super.z(i9eVar, i, id7Var, obj);
                }
                break;
            default:
                super.z(i9eVar, i, id7Var, obj);
                break;
        }
    }
}
