import { useRive } from "@rive-app/react-canvas";

export function CheckmarkIcon() {
  const { RiveComponent } = useRive({
    src: "/icons/checkmark.riv",
    stateMachines: "State Machine 1",
    autoplay: true,
  });

  return <RiveComponent style={{ width: 48, height: 48 }} />;
}
