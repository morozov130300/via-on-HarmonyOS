package defpackage;

import android.content.Context;
import android.speech.tts.TextToSpeech;
import android.speech.tts.UtteranceProgressListener;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class cd3 {
    public final TextToSpeech a;
    public Runnable b;
    public String c;
    public float e = 1.0f;
    public String f = null;
    public Runnable g = null;
    public int d = 0;

    public cd3(Context context) {
        this.a = new TextToSpeech(context, new TextToSpeech.OnInitListener() { // from class: bd3
            @Override // android.speech.tts.TextToSpeech.OnInitListener
            public final void onInit(int i) {
                cd3.a(this.a, i);
            }
        });
    }

    public static /* synthetic */ void a(cd3 cd3Var, int i) {
        if (i != 0) {
            cd3Var.d = 3;
        } else {
            cd3Var.d = 1;
            cd3Var.f();
            String str = cd3Var.f;
            if (str != null) {
                cd3Var.h(str, cd3Var.g);
            }
        }
        cd3Var.f = null;
        cd3Var.g = null;
    }

    public int e() {
        return this.d;
    }

    public final void f() {
        this.a.setSpeechRate(this.e);
        int language = this.a.setLanguage(Locale.getDefault());
        if (language == -1 || language == -2) {
            he3.i("Language %s is not supported", ro1.n(Locale.getDefault()));
        }
        this.a.setOnUtteranceProgressListener(new a());
    }

    public void g(float f) {
        this.e = f;
        int i = this.d;
        if (i == 1 || i == 2) {
            this.a.setSpeechRate(f);
        }
    }

    public boolean h(String str, Runnable runnable) {
        if (str == null) {
            if (runnable != null) {
                runnable.run();
            }
            return true;
        }
        int i = this.d;
        if (i == 3 || i == 4) {
            he3.i("cannot speak message, state: %d", Integer.valueOf(i));
            return false;
        }
        if (i == 0) {
            this.f = str;
            this.g = runnable;
            return false;
        }
        this.d = 2;
        this.b = runnable;
        String string = UUID.randomUUID().toString();
        this.c = string;
        this.a.speak(str, 0, null, string);
        return true;
    }

    public void i() {
        if (this.d == 2) {
            this.d = 1;
        }
        this.b = null;
        this.a.stop();
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends UtteranceProgressListener {
        public a() {
        }

        @Override // android.speech.tts.UtteranceProgressListener
        public void onDone(String str) {
            cd3.this.d = 1;
            if (cd3.this.b == null || !str.equals(cd3.this.c)) {
                return;
            }
            cd3.this.b.run();
        }

        @Override // android.speech.tts.UtteranceProgressListener
        public void onError(String str) {
            cd3.this.d = 1;
            if (cd3.this.b == null || !str.equals(cd3.this.c)) {
                return;
            }
            cd3.this.b.run();
        }

        @Override // android.speech.tts.UtteranceProgressListener
        public void onStart(String str) {
        }
    }
}
