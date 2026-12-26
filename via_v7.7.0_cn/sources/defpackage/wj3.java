package defpackage;

import com.tuyafeng.wormhole.UserAgentPreset;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class wj3 implements p82 {
    public final s82 a;
    public final r82 b;

    public wj3(s82 s82Var, r82 r82Var) {
        this.a = s82Var;
        this.b = r82Var;
    }

    public static m22 c(int i, String str) {
        UserAgentPreset userAgentPreset;
        if (i == 2) {
            userAgentPreset = UserAgentPreset.WINDOWS_CHROME;
        } else if (i == 3) {
            userAgentPreset = UserAgentPreset.WINDOWS_IE;
        } else if (i == 4) {
            userAgentPreset = UserAgentPreset.IPHONE;
        } else if (i == 5) {
            userAgentPreset = UserAgentPreset.SYMBIAN;
        } else {
            if (i == 6) {
                return new m22(-999, str);
            }
            userAgentPreset = UserAgentPreset.DEFAULT;
        }
        return new m22(Integer.valueOf(userAgentPreset.getPresetId()), userAgentPreset.getUserAgent());
    }

    @Override // defpackage.p82
    public void a() {
        m22 m22VarC = c(this.a.getInt("agentchoose", 0), this.a.getString("userAgentString", ""));
        this.b.D(((Integer) m22VarC.a).intValue());
        if (tk3.g(((Integer) m22VarC.a).intValue())) {
            this.b.Y1((String) m22VarC.b);
        }
    }

    @Override // defpackage.p82
    public int b() {
        return 6;
    }
}
