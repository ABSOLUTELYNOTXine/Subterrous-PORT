#version 150

uniform sampler2D DiffuseSampler;

in vec2 texCoord;

uniform float DesaturationAmount;
uniform vec3 Gray;

out vec4 fragColor;

void main(){
    vec4 color = texture(DiffuseSampler, texCoord);
    float RedValue = mix(color.rgb.r, dot(color.rgb, Gray), DesaturationAmount);
    float GreenValue = mix(color.rgb.g, dot(color.rgb, Gray), DesaturationAmount);
    float BlueValue = mix(color.rgb.b, dot(color.rgb, Gray), DesaturationAmount);
    vec3 OutColor = vec3(RedValue, GreenValue, BlueValue);
    float contrastAmount = 1.0 + (0.1 * DesaturationAmount);
    vec3 contrasted = (OutColor - 0.5) * contrastAmount + 0.5;
    fragColor = vec4(contrasted, 1.0);
}
