package defpackage;

import android.graphics.RuntimeShader;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public final class b16 implements yid {
    public final RuntimeShader a;

    public b16(RuntimeShader runtimeShader) {
        this.a = runtimeShader;
    }

    @Override // defpackage.yid
    public final void a(String str, float f, float f2, float f3, float f4) {
        this.a.setFloatUniform(str, f, f2, f3, f4);
    }

    @Override // defpackage.yid
    public final void b(String str, Shader shader) {
        shader.getClass();
        this.a.setInputShader(str, shader);
    }

    @Override // defpackage.yid
    public final void c(String str, float f, float f2) {
        this.a.setFloatUniform(str, f, f2);
    }

    @Override // defpackage.yid
    public final void d(float f, String str) {
        this.a.setFloatUniform(str, f);
    }

    @Override // defpackage.yid
    public final void e(String str, long j) {
        this.a.setColorUniform(str, zid.d(j));
    }
}
