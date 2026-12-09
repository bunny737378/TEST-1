package defpackage;

import android.graphics.RenderEffect;
import android.graphics.RuntimeShader;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class sie {
    public final fb9 a;
    public final int b;
    public final RuntimeShader c;
    public final long d;
    public final long e;
    public final j56 f;
    public final j56 g;

    public sie(ku1 ku1Var, fb9 fb9Var, ztk ztkVar) {
        this.a = fb9Var;
        int iCeil = (int) Math.ceil(fb9Var.i * 2.0f);
        this.b = iCeil;
        n81.c();
        RuntimeShader runtimeShader = new RuntimeShader(dbg.A("shader content", "half4 map(float2 p) { return content.eval(p); }", gb9.b, gb9.a));
        float[] fArr = shg.g;
        runtimeShader.setFloatUniform("uK1", fArr[0], fArr[1], fArr[2]);
        runtimeShader.setFloatUniform("uK2", fArr[3], fArr[4], fArr[5]);
        boolean z = fb9Var.d;
        float[] fArr2 = z ? shg.s : shg.f;
        runtimeShader.setFloatUniform("uF0", fArr2[0], fArr2[1], fArr2[2]);
        runtimeShader.setFloatUniform("uPrism", z ? 1.0f : 0.0f);
        float f = iCeil;
        runtimeShader.setFloatUniform("uSize", f, f);
        runtimeShader.setFloatUniform("uStep", ku1Var.b());
        this.c = runtimeShader;
        long j = fb9Var.p;
        ned nedVar = in2.f;
        this.d = wl2.b(j, nedVar);
        this.e = wl2.b(-64721626687602688L, nedVar);
        this.f = d(ku1Var, null);
        this.g = d(ku1Var, ztkVar);
    }

    public static long c(float f) {
        return rn3.g((f * 0.3f) + 0.45f, 0.0f, 0.0f, null, 24);
    }

    public final void a(ph4 ph4Var, float f, boolean z) {
        double d = f;
        this.c.setFloatUniform("uTurn", (float) Math.cos(d), (float) Math.sin(d));
        long j = z ? this.e : this.d;
        this.c.setFloatUniform("uIn", wl2.h(j), wl2.g(j), wl2.e(j));
        RuntimeShader runtimeShader = this.c;
        fb9 fb9Var = this.a;
        runtimeShader.setFloatUniform("uDome", z ? fb9Var.h : fb9Var.g);
        this.c.setFloatUniform("uSatin", z ? 0.55f : 0.0f);
        j56 j56Var = z ? this.g : this.f;
        RenderEffect renderEffectCreateRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(this.c, "content");
        renderEffectCreateRuntimeShaderEffect.getClass();
        j56Var.l(new bx(renderEffectCreateRuntimeShaderEffect));
        float f2 = (-this.b) / 2.0f;
        ((p26) ph4Var.E0().t).E(f2, f2);
        try {
            qt.t(ph4Var, j56Var);
        } finally {
            float f3 = -f2;
            ((p26) ph4Var.E0().t).E(f3, f3);
        }
    }

    public final void b(ei7 ei7Var, ztk ztkVar) {
        float[] fArr = shg.c;
        fb9 fb9Var = this.a;
        ph4.d1(ei7Var, fb9Var.j, c(fArr[1]), 0.0f, null, 60);
        for (int i = 0; i < 9; i++) {
            int i2 = i << 1;
            ph4.d1(ei7Var, whg.l(fb9Var.c, fb9Var.e * fArr[i2]), c(fArr[i2 + 1]), 0.0f, null, 60);
        }
        if (ztkVar == null) {
            ph4.d1(ei7Var, fb9Var.k, c(0.0f), 0.0f, null, 60);
            ph4.d1(ei7Var, fb9Var.l, rn3.g(0.32f, 0.0f, 0.0f, null, 24), 0.0f, new gdg(fb9Var.m * 0.9f, 0.0f, 1, 1, null, 18), 52);
            ph4.d1(ei7Var, fb9Var.l, rn3.g(0.32f, 0.0f, 1.0f, null, 24), 0.0f, new gdg(fb9Var.m * 0.75f, 0.0f, 1, 1, null, 18), 52);
            return;
        }
        List<gr4> list = (List) ztkVar.t;
        ph4.d1(ei7Var, fb9Var.k, rn3.g(0.45f, 1.0f, 0.0f, null, 24), 0.0f, null, 60);
        gdg gdgVar = new gdg(fb9Var.f * 0.006f, 0.0f, 0, 1, null, 22);
        for (gr4 gr4Var : list) {
            whg.e(ei7Var, gr4Var.a, 0.0f, gr4Var.b, c(0.0f), gdgVar);
        }
        long jG = rn3.g(0.39f, 0.0f, 1.0f, null, 24);
        for (gr4 gr4Var2 : list) {
            whg.e(ei7Var, gr4Var2.a, 0.0f, gr4Var2.b, jG, zb5.a);
        }
    }

    public final j56 d(ku1 ku1Var, ztk ztkVar) {
        bf0 bf0Var = ku1Var.v;
        bf0Var.getClass();
        j56 j56VarB = ((f56) bf0Var.b()).b();
        long j = this.b;
        hyd hydVar = new hyd(this, ztkVar, (byte) 4);
        eh7 layoutDirection = ku1Var.q.getLayoutDirection();
        ei7 ei7Var = ku1Var.u;
        ei7Var.getClass();
        ai2 ai2Var = ei7Var.q.t;
        ei7Var.A((j << 32) | (j & 4294967295L), new t9((Object) hydVar, (Object) ei7Var, (Object) ku1Var, (Object) layoutDirection, (Object) ai2Var.b(), (Object) ai2Var.J(), (byte) 6), j56VarB);
        return j56VarB;
    }
}
