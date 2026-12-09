package defpackage;

import android.graphics.Bitmap;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.renderscript.Type;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes3.dex */
public final class a6d {
    public final long a;
    public final ScriptIntrinsicBlur c;
    public final Allocation d;
    public final Allocation e;
    public final Bitmap f;
    public volatile boolean h;
    public final ReentrantLock b = new ReentrantLock();
    public final rp1 g = rn3.d(-1, 6, null);

    public a6d(RenderScript renderScript, long j) {
        this.a = j;
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        Allocation allocationCreateTyped = Allocation.createTyped(renderScript, new Type.Builder(renderScript, Element.U8_4(renderScript)).setX(i).setY(i2).create(), 33);
        allocationCreateTyped.getClass();
        this.d = allocationCreateTyped;
        allocationCreateTyped.setOnBufferAvailableListener(new Allocation.OnBufferAvailableListener() { // from class: z5d
            @Override // android.renderscript.Allocation.OnBufferAvailableListener
            public final void onBufferAvailable(Allocation allocation) {
                a6d a6dVar = this.a;
                ReentrantLock reentrantLock = a6dVar.b;
                reentrantLock.lock();
                try {
                    if (!a6dVar.h) {
                        allocation.ioReceive();
                        rp1 rp1Var = a6dVar.g;
                        Object objJ = rp1Var.j(woi.a);
                        if (objJ instanceof i42) {
                            Object obj = ((j42) bf3.b0(ip4.q, new a0(rp1Var, null, (byte) 20))).a;
                        }
                    }
                } finally {
                    reentrantLock.unlock();
                }
            }
        });
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        this.f = bitmapCreateBitmap;
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScript, bitmapCreateBitmap);
        allocationCreateFromBitmap.getClass();
        this.e = allocationCreateFromBitmap;
        ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScript, Element.U8_4(renderScript));
        scriptIntrinsicBlurCreate.getClass();
        this.c = scriptIntrinsicBlurCreate;
        scriptIntrinsicBlurCreate.setInput(allocationCreateTyped);
    }
}
